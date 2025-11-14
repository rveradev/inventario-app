package cl.unab.inventarioapp.ui.room

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.inventarioapp.data.db.entity.Producto
import cl.unab.inventarioapp.data.db.repository.ProductoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> = _productos

    private val _cargando = MutableLiveData(false)
    val cargando: LiveData<Boolean> = _cargando

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    fun cargarProductos() {
        viewModelScope.launch(Dispatchers.IO) {
            _cargando.postValue(true)
            try {
                val lista = repository.getAllProductos()
                _productos.postValue(lista)
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR al cargar: ${e.message}")
            } finally {
                _cargando.postValue(false)
            }
        }

    }

    fun insertarProducto(nombre: String, descripcion: String, cantidad: Int, precio: Int) {
        _error.postValue(null)

        if (cantidad <= 0) {
            _error.value = "La cantidad debe ser un valor positivo."
            return
        }

        if (precio <= 0) {
            _error.value = "El precio debe ser un valor positivo."
            return
        }

        viewModelScope.launch {
            try {
                val nuevoProducto = Producto(
                    nombre = nombre,
                    descripcion = descripcion,
                    cantidad = cantidad,
                    precio = precio
                )

                repository.insertar(nuevoProducto)
                cargarProductos()
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR al crear: ${e.message}")
            }
        }
    }

    fun actualizarProducto(id: Int, nombre: String, descripcion: String, cantidad: Int, precio: Int) {
        _error.postValue(null)

        if (cantidad <= 0) {
            _error.value = "La cantidad debe ser un valor positivo."
            return
        }

        if (precio <= 0) {
            _error.value = "El precio debe ser un valor positivo."
            return
        }

        viewModelScope.launch {
            try {
                val productoActualizado = Producto(
                    id = id,
                    nombre = nombre,
                    descripcion = descripcion,
                    cantidad = cantidad,
                    precio = precio
                )
                repository.actualizar(productoActualizado)
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR al actualizar: ${e.message}")
            }
        }
    }

    fun eliminarProducto(producto: Producto) {
        _error.postValue(null)
        viewModelScope.launch {
            try {

                repository.eliminar(producto)
                cargarProductos()
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR al eliminar: ${e.message}")
            }
        }
    }

    fun limpiarError() {
        _error.postValue(null)
    }
}