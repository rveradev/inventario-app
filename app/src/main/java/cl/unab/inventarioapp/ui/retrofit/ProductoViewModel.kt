package cl.unab.inventarioapp.ui.retrofit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.inventarioapp.data.remote.model.Health
import cl.unab.inventarioapp.data.remote.model.LastId
import cl.unab.inventarioapp.data.remote.model.Producto
import cl.unab.inventarioapp.data.remote.repository.ProductoRepository
import kotlinx.coroutines.launch

class ProductoViewModel(
    private val repository: ProductoRepository = ProductoRepository()
) : ViewModel() {

    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> = _productos

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    private val _healthStatus = MutableLiveData<String?>(null)
    val healthStatus: LiveData<String?> = _healthStatus

    fun cargarProductos() {
        if (_productos.value?.isNotEmpty() == true) return

        viewModelScope.launch {
            _isLoading.postValue(true)
            _error.postValue(null)
            try {
                val result = repository.getAllProductos()
                _productos.postValue(result)
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR: ${e.message}")
            } finally {
                _isLoading.postValue(false)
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
                val idData: LastId = repository.getLastId()
                val nuevoId = idData.next_id

                val nuevoProducto = Producto(
                    id = nuevoId,
                    nombre = nombre,
                    descripcion = descripcion,
                    cantidad = cantidad,
                    precio = precio
                )

                repository.createProducto(nuevoProducto)
                val currentList = _productos.value.orEmpty().toMutableList()
                currentList.add(nuevoProducto)
                _productos.postValue(currentList)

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
                repository.updateProducto(id, productoActualizado)

                val currentList = _productos.value.orEmpty().toMutableList()
                val productoIndex = currentList.indexOfFirst { it.id == id }
                if (productoIndex != -1) {
                    currentList[productoIndex] = productoActualizado
                }

                _productos.postValue(currentList)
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
                repository.deleteProducto(producto.id)

                val currentList = _productos.value.orEmpty().toMutableList()
                val productoIndex = currentList.indexOfFirst { it.id == producto.id }
                if (productoIndex != -1) {
                    currentList.removeAt(productoIndex)
                }

                _productos.postValue(currentList)
                _error.postValue(null)
            } catch (e: Exception) {
                _error.postValue("ERROR al eliminar: ${e.message}")
            }
        }
    }

    fun checkApiHealth() {
        viewModelScope.launch {
            try {
                val statusMessage: Health = repository.checkHealth()
                _healthStatus.postValue("API STATUS: ${statusMessage.status}")
            } catch (e: Exception) {
                _healthStatus.postValue("API ERROR: ${e.message}")
            }
        }
    }

    fun clearError() {
        _error.postValue(null)
    }

    fun clearHealthStatus() {
        _healthStatus.postValue(null)
    }
}