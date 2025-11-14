package cl.unab.inventarioapp.ui.room

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import cl.unab.inventarioapp.data.db.AppDatabase
import cl.unab.inventarioapp.data.db.entity.Producto
import cl.unab.inventarioapp.data.db.repository.ProductoRepository
import cl.unab.inventarioapp.databinding.FragmentUpdateBinding

class UpdateFragment : Fragment() {

    private var _binding: FragmentUpdateBinding? = null
    private val binding get() = _binding!!

    private val productoDao by lazy { AppDatabase.getDB(requireContext()).productoDao() }
    private val productoRepository by lazy { ProductoRepository(productoDao) }
    private val viewModelFactory by lazy { ProductoViewModelFactory(productoRepository) }
    private val viewModel: ProductoViewModel by viewModels { viewModelFactory }

    private val args: UpdateFragmentArgs by navArgs()
    private lateinit var productoActual: Producto

    companion object {
        fun newInstance() = UpdateFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpdateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        productoActual = args.producto
        cargarProducto(productoActual)
        setupListeners()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun cargarProducto(producto: Producto) {
        binding.etId.setText(producto.id.toString())
        binding.etNombre.setText(producto.nombre)
        binding.etDescripcion.setText(producto.descripcion)
        binding.etCantidad.setText(producto.cantidad.toString())
        binding.etPrecio.setText(producto.precio.toString())

        binding.etId.isEnabled = false
    }

    private fun setupListeners() {
        binding.btnCancelar.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnGuardar.setOnClickListener {
            actualizarProducto()
        }
    }

    private fun actualizarProducto() {
        val id = productoActual.id
        val nombre = binding.etNombre.text.toString().trim()
        val descripcion = binding.etDescripcion.text.toString().trim()
        val cantidadStr = binding.etCantidad.text.toString()
        val precioStr = binding.etPrecio.text.toString()

        if(nombre.isEmpty()){
            binding.etNombre.error = "Nombre Obligatorio"
            binding.etNombre.requestFocus()
            return
        }
        if(cantidadStr.isEmpty()){
            binding.etCantidad.error = "Cantidad Obligatorio"
            binding.etCantidad.requestFocus()
            return
        }
        if(precioStr.isEmpty()){
            binding.etPrecio.error = "Precio Obligatorio"
            binding.etPrecio.requestFocus()
            return
        }

        val cantidad = cantidadStr.toIntOrNull() ?: 0
        val precio = precioStr.toIntOrNull() ?: 0

        viewModel.actualizarProducto(id, nombre, descripcion, cantidad, precio)

        Toast.makeText(requireContext(), "Producto '${productoActual.nombre}' actualizado exitosamente!", Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }

}