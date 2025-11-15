package cl.unab.inventarioapp.data.remote.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val cantidad: Int,
    val precio: Int
) : Parcelable