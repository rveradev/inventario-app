package cl.unab.inventarioapp.ui.retrofit

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import cl.unab.inventarioapp.data.remote.model.Producto
import cl.unab.inventarioapp.databinding.FragmentUpdate2Binding
import kotlin.getValue

class UpdateFragment : Fragment() {

    private var _binding: FragmentUpdate2Binding? = null
    private val binding get() = _binding!!

    private val viewModel: ProductoViewModel by viewModels()
    private val args: UpdateFragmentArgs by navArgs()
    private lateinit var productoActual: Producto

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUpdate2Binding.inflate(inflater, container, false)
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
        if(descripcion.isEmpty()){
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