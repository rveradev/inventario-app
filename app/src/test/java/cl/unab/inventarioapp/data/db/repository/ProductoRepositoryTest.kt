package cl.unab.inventarioapp.data.db.repository

import cl.unab.inventarioapp.data.db.dao.ProductoDao
import cl.unab.inventarioapp.data.db.entity.Producto
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class ProductoRepositoryTest {
    private val mockDao: ProductoDao = mock()
    private lateinit var repository: ProductoRepository

    // Datos de prueba
    private val itemProducto = Producto(1, "Monitor", "", 300, 10)
    private val listaProductos = listOf(
        Producto(1, "Monitor", "", 300, 10),
        Producto(2, "Mouse", "", 25, 50)
    )

    @Before
    fun setUp() {
        repository = ProductoRepository(mockDao)
    }

    @Test
    fun `getAllProductos devuelve la lista de productos del DAO`() {
        runBlocking {
            // Mockear para que devuelva la lista de prueba
            whenever(mockDao.getAll()).doReturn(listaProductos)

            val result = repository.getAllProductos()

            assertEquals(2, result.size)
            assertEquals(listaProductos, result)

            // Verificar que la funcion fue llamada
            verify(mockDao).getAll()
        }
    }

    @Test
    fun `insertar llama a la funcion insert del DAO`() {
        runBlocking {
            repository.insertar(itemProducto)

            verify(mockDao).insert(itemProducto)
        }
    }

    @Test
    fun `getProductoById devuelve null si el DAO no encuentra el producto`() {
        runBlocking {
            val idInexistente = 99
            whenever(mockDao.getById(idInexistente)).doReturn(null)

            val result = repository.getProductoById(idInexistente)

            assertNull("El resultado debe ser null", result)

            verify(mockDao).getById(idInexistente)
            verify(mockDao, never()).getAll()
            verify(mockDao, never()).insert(any())
        }
    }

    @Test
    fun `eliminarProductoById llama a la funcion deleteById del DAO`() { // Corregido el estilo de la función
        runBlocking {
            val idAEliminar = 1
            repository.eliminarProductoById(idAEliminar)

            verify(mockDao).deleteById(idAEliminar)
        }
    }
}