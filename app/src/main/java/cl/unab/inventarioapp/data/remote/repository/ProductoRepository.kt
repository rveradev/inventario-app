package cl.unab.inventarioapp.data.remote.repository

import cl.unab.inventarioapp.data.remote.ApiException
import cl.unab.inventarioapp.data.remote.RetrofitClient
import cl.unab.inventarioapp.data.remote.model.Health
import cl.unab.inventarioapp.data.remote.model.LastId
import cl.unab.inventarioapp.data.remote.model.Producto
import cl.unab.inventarioapp.data.remote.service.ProductoService

class ProductoRepository(
    private val api: ProductoService = RetrofitClient.productoService
) {
    // --- LECTURA ---
    suspend fun getAllProductos(): List<Producto> {
        val response = api.getAllProductos()
        if (response.isSuccessful) return (response.body() ?: emptyList())

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun getProductoById(id: Int): Producto {
        val response = api.getProductoById(id)
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun checkHealth(): Health {
        val response = api.checkHealth()
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun getLastId(): LastId {
        val response = api.getLastId()
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }


    // --- ESCRITURA ---
    suspend fun createProducto(producto: Producto): Producto {
        val response = api.createProducto(producto)
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun updateProducto(id: Int, producto: Producto): Producto {
        val response = api.updateProducto(id, producto)
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun patchProducto(id: Int, producto: Producto): Producto {
        val response = api.patchProducto(id, producto)
        if (response.isSuccessful) return response.body()!!

        throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    suspend fun deleteProducto(id: Int) {
        val response = api.deleteProducto(id)
        if (!response.isSuccessful) {
            throw ApiException("Error ${response.code()}: ${response.errorBody()?.string()}")
        }
    }
}