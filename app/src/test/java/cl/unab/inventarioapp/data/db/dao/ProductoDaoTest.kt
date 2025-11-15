package cl.unab.inventarioapp.data.db.dao

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import cl.unab.inventarioapp.data.db.AppDatabase
import cl.unab.inventarioapp.data.db.entity.Producto
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner // Importante
import java.io.IOException

@RunWith(RobolectricTestRunner::class)
class ProductoDaoUnitTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var database: AppDatabase
    private lateinit var productoDao: ProductoDao

    private val producto1 = Producto(1, "Laptop","", 1200, 5)
    private val producto2 = Producto(2, "Teclado", "", 50, 15)

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        productoDao = database.productoDao()
    }

    @After
    @Throws(IOException::class)
    fun teardown() {
        database.close()
    }

    @Test
    fun `insertAndGetAll devuelve todos los productos insertados`() = runBlocking {
        productoDao.insert(producto2)
        productoDao.insert(producto1)
        val productos = productoDao.getAll()
        assertEquals(2, productos.size)
        assertEquals(producto1.id, productos[0].id)
        assertEquals(producto2.id, productos[1].id)
    }

    @Test
    fun `getById devuelve el producto correcto`() = runBlocking {
        productoDao.insert(producto1)
        productoDao.insert(producto2)

        val producto = productoDao.getById(producto2.id)

        assertEquals(producto2, producto)
    }

    @Test
    fun `update modifica correctamente el stock del producto`() = runBlocking {
        productoDao.insert(producto1)
        val nuevoStock = 20
        val productoActualizado = producto1.copy(cantidad = nuevoStock)

        productoDao.update(productoActualizado)

        val productoVerificado = productoDao.getById(producto1.id)
        assertEquals(nuevoStock, productoVerificado?.cantidad)
    }


    @Test
    fun `getById devuelve null si el productoId no existe`() = runBlocking {
        productoDao.insert(producto1)
        val idInexistente = 999
        val productoInexistente = productoDao.getById(idInexistente)
        assertNull("Se esperaba que devolviera null", productoInexistente)
    }
}