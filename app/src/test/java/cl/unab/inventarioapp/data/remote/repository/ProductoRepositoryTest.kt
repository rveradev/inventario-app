package cl.unab.inventarioapp.data.remote.repository

import cl.unab.inventarioapp.data.remote.ApiException
import cl.unab.inventarioapp.data.remote.model.Health
import cl.unab.inventarioapp.data.remote.model.LastId
import cl.unab.inventarioapp.data.remote.model.Producto
import cl.unab.inventarioapp.data.remote.service.ProductoService
import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import retrofit2.Response

class ProductoRepositoryTest {

    private val mockApi: ProductoService = mock()
    private lateinit var repository: ProductoRepository

    // Datos de prueba
    private val productoTest = Producto(1, "Monitor", "", 300, 1000)
    private val listaProductos = listOf(productoTest, productoTest.copy(id = 2))
    private val healthOk = Health("ok", "user")
    private val lastId = LastId(99, 100)

    // Respuesta de Error
    private val errorBody = "{\"message\":\"Recurso no encontrado\"}"
    private val errorResponse: Response<Producto> = Response.error(
        404,
        errorBody.toResponseBody("application/json".toMediaTypeOrNull())
    )

    @Before
    fun setUp() {
        repository = ProductoRepository(mockApi)
    }

    @Test
    fun `getAllProductos retorna la lista si la respuesta es exitosa`() = runBlocking {
        whenever(mockApi.getAllProductos()).thenReturn(Response.success(listaProductos))

        val result = repository.getAllProductos()

        assertEquals(listaProductos, result)
    }

    @Test(expected = ApiException::class)
    fun `getAllProductos debe lanzar ApiException si la respuesta no es exitosa`(): Unit = runBlocking {
        val errorResponseList: Response<List<Producto>> = Response.error(
            404,
            errorBody.toResponseBody("application/json".toMediaTypeOrNull())
        )
        whenever(mockApi.getAllProductos()).thenReturn(errorResponseList)


        repository.getAllProductos()
    }

    @Test
    fun `getProductoById debe retornar el producto si la respuesta es exitosa`() = runBlocking {
        whenever(mockApi.getProductoById(1)).thenReturn(Response.success(productoTest))

        val result = repository.getProductoById(1)

        assertEquals(productoTest, result)
    }

    @Test
    fun `createProducto debe retornar el producto creado si la respuesta es 201`() = runBlocking {
        val createdResponse: Response<Producto> = Response.success(201, productoTest)
        whenever(mockApi.createProducto(productoTest)).thenReturn(createdResponse)

        val result = repository.createProducto(productoTest)

        assertEquals(productoTest, result)
    }

    @Test
    fun `deleteProducto elimina sin excepcion si la respuesta es exitosa`() = runBlocking {
        val successDeleteResponse: Response<Unit> = Response.success(204, Unit)
        whenever(mockApi.deleteProducto(10)).thenReturn(successDeleteResponse)

        repository.deleteProducto(10)

        assertTrue(true)
    }

    @Test(expected = ApiException::class)
    fun `deleteProducto debe lanzar ApiException si la respuesta no es 2xx`() = runBlocking {
        val errorDeleteResponse: Response<Unit> = Response.error(
            500,
            "Server Error".toResponseBody("text/plain".toMediaTypeOrNull())
        )
        whenever(mockApi.deleteProducto(10)).thenReturn(errorDeleteResponse)

        repository.deleteProducto(10)
    }

    @Test
    fun `checkHealth retorna Health si la respuesta es exitosa`() = runBlocking {
        whenever(mockApi.checkHealth()).thenReturn(Response.success(healthOk))

        val result = repository.checkHealth()

        assertEquals(healthOk.status, result.status)
    }
}