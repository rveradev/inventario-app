package cl.unab.inventarioapp.data.remote.service


import cl.unab.inventarioapp.data.remote.model.Health
import cl.unab.inventarioapp.data.remote.model.LastId
import cl.unab.inventarioapp.data.remote.model.Producto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductoService {

    @GET("health")
    suspend fun checkHealth(): Response<Health>

    @GET("productos/lastid")
    suspend fun getLastId(): Response<LastId>

    @GET("productos")
    suspend fun getAllProductos(): Response<List<Producto>>

    @GET("productos/{id}")
    suspend fun getProductoById(@Path("id") id: Int): Response<Producto>

    @POST("productos")
    suspend fun createProducto(@Body producto: Producto): Response<Producto>

    @PUT("productos/{id}")
    suspend fun updateProducto(@Path("id") id: Int, @Body producto: Producto): Response<Producto>

    @PATCH("productos/{id}")
    suspend fun patchProducto(@Path("id") id: Int, @Body producto: Producto): Response<Producto>

    @DELETE("productos/{id}")
    suspend fun deleteProducto(@Path("id") id: Int): Response<Unit>
}