package cl.unab.inventarioapp.data.db.repository

import cl.unab.inventarioapp.data.db.dao.ProductoDao
import cl.unab.inventarioapp.data.db.entity.Producto
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val dao: ProductoDao) {

    // LEER - REACTIVO
    val getAllProductos: Flow<List<Producto>> = dao.getAll()

    // LEER por ID
    suspend fun getProductoById(id: Int): Producto? {
        return dao.getById(id)
    }

    // CREAR
    suspend fun insertar(producto: Producto) {
        dao.insert(producto)
    }

    // ACTUALIZAR
    suspend fun actualizar(producto: Producto) {
        dao.update(producto)
    }

    // ELIMINAR
    suspend fun eliminar(producto: Producto) {
        dao.delete(producto)
    }

    // ELIMINAR por ID
    suspend fun eliminarProductoById(id: Int) {
        dao.deleteById(id)
    }


}