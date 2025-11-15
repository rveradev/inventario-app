package cl.unab.inventarioapp.data.remote

import cl.unab.inventarioapp.data.remote.service.ProductoService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://evaluacion-6-341597259134.europe-west1.run.app/rafael/"

    private val retrofitInstance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val productoService: ProductoService by lazy {
        retrofitInstance.create(ProductoService::class.java)
    }
}
