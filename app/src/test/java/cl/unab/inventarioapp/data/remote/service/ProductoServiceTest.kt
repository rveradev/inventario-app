package cl.unab.inventarioapp.data.remote.service

import cl.unab.inventarioapp.data.remote.model.Health
import cl.unab.inventarioapp.data.remote.model.Producto
import com.google.gson.Gson
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.HttpURLConnection

class ProductoServiceTest {

    private lateinit var server: MockWebServer
    private lateinit var service: ProductoService
    private val gson = Gson()

    // Datos de prueba
    private val testProducto = Producto(
        id = 10,
        nombre = "Teclado Mecánico",
        descripcion = "RGB",
        cantidad = 5,
        precio = 75
    )

    @Before
    fun setup() {
        server = MockWebServer()
        server.start()

        service = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductoService::class.java)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }

    @Test
    fun `checkHealth verificar endpoint health`() = runBlocking {
        val mockHealth = Health("ok", "rafael")
        val jsonResponse = gson.toJson(mockHealth)

        server.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(jsonResponse)
        )

        val response = service.checkHealth()

        // Verificar la solicitud que Retrofit envio
        val request = server.takeRequest()
        assertEquals("/health", request.path)
        assertEquals("GET", request.method)

        // Verificar la respuesta
        assertTrue(response.isSuccessful)
        assertEquals(mockHealth.status, response.body()?.status)
    }

    @Test
    fun `getAllProductos verificar lectura de todos los productos`() = runBlocking {
        val mockList = listOf(testProducto, testProducto.copy(id = 11, nombre = "Mouse"))
        val jsonResponse = gson.toJson(mockList)

        server.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(jsonResponse)
        )

        val response = service.getAllProductos()

        val request = server.takeRequest()
        assertEquals("/productos", request.path)
        assertTrue(response.isSuccessful)

        assertEquals(2, response.body()?.size)
        assertEquals("Teclado Mecánico", response.body()?.first()?.nombre)
    }

    @Test
    fun `createProducto verificar creacion de producto`() = runBlocking {
        val jsonResponse = gson.toJson(testProducto)

        server.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_CREATED)
                .setBody(jsonResponse)
        )

        service.createProducto(testProducto)


        val request = server.takeRequest()
        assertEquals("POST", request.method)
        assertEquals("/productos", request.path)

        // Verificar que el cuerpo de la solicitud
        val sentJson = request.body.readUtf8()
        assertEquals(gson.toJson(testProducto), sentJson)
    }

    @Test
    fun `deleteProducto verificar eliminacion por id`() = runBlocking {
        val idToDelete = 5
        server.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_NO_CONTENT)
        )

        val response = service.deleteProducto(idToDelete)

        val request = server.takeRequest()
        assertEquals("DELETE", request.method)
        assertEquals("/productos/$idToDelete", request.path)
        assertTrue(response.isSuccessful)
    }

    @Test
    fun `updateProducto verificar actualizacion de producto`() = runBlocking {
        val idToUpdate = testProducto.id
        val updatedProducto = testProducto.copy(precio = 99)
        val jsonResponse = gson.toJson(updatedProducto)

        server.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(jsonResponse)
        )

        service.updateProducto(idToUpdate, updatedProducto)

        val request = server.takeRequest()
        assertEquals("PUT", request.method)
        assertEquals("/productos/$idToUpdate", request.path)

        // Verificar que el cuerpo enviado corresponde al producto actualizado
        val sentJson = request.body.readUtf8()
        assertEquals(gson.toJson(updatedProducto), sentJson)
    }
}