package cl.unab.inventarioapp.ui.room

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.inventarioapp.data.db.AppDatabase
import cl.unab.inventarioapp.data.db.entity.Producto
import cl.unab.inventarioapp.data.db.repository.ProductoRepository
import cl.unab.inventarioapp.databinding.FragmentRoomBinding
import cl.unab.inventarioapp.ui.room.ProductoAdapter
import kotlinx.coroutines.launch


class RoomFragment : Fragment() {

    private var _binding: FragmentRoomBinding? = null
    private val binding get() = _binding!!

    private val productoDao by lazy { AppDatabase.getDB(requireContext()).productoDao() }
    private val productoRepository by lazy { ProductoRepository(productoDao) }
    private val viewModelFactory by lazy { ProductoViewModelFactory(productoRepository) }

    private val viewModel: ProductoViewModel by viewModels { viewModelFactory }
    private lateinit var productoAdapter: ProductoAdapter

    companion object {
        fun newInstance() = RoomFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRoomBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerview()
        setupObserver()
        setupListener()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecyclerview(){
        productoAdapter = ProductoAdapter(
            onModificarClick = ::modificarProducto,
            onEliminarClick = ::eliminarProducto
        )

        with(binding.rvProductos) {
            layoutManager = LinearLayoutManager(context)
            adapter = productoAdapter
            addItemDecoration(
                DividerItemDecoration(
                    context,
                    LinearLayoutManager.VERTICAL
                )
            )
        }
    }

    private fun setupObserver(){
        viewModel.productos

        viewModel.productos.observe(viewLifecycleOwner) {
            productoAdapter.submitList(it)
        }

        viewModel.error.observe(viewLifecycleOwner) {
            if (it != null) {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                viewModel.limpiarError()
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.cargarProductos()
            }
        }
    }

    private fun setupListener(){
        binding.btnGuardar.setOnClickListener {
            guardarProducto()
        }
    }

    private fun modificarProducto(producto: Producto) {
        val action = RoomFragmentDirections.actionRoomFragmentToUpdateFragment(producto)
        findNavController().navigate(action)
    }

    private fun eliminarProducto(producto: Producto) {
        AlertDialog.Builder(requireContext())
            .setTitle("Confirmar Eliminación")
            .setMessage("¿Desea eliminar este producto?")
            .setPositiveButton("Sí, Eliminar") { dialog, which ->
                viewModel.eliminarProducto(producto)
            }
            .setNegativeButton("Cancelar") { dialog, which ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

    private fun guardarProducto() {
        val nombre = binding.etNombre.text.toString().trim()
        val descripcion = binding.etDescripcion.text.toString().trim()
        val cantidadStr = binding.etCantidad.text.toString()
        val precioStr = binding.etPrecio.text.toString()

        // Verificar campos vacios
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
        viewModel.insertarProducto(nombre, descripcion, cantidad, precio)

        binding.etNombre.text.clear()
        binding.etDescripcion.text.clear()
        binding.etCantidad.text.clear()
        binding.etPrecio.text.clear()

        Toast.makeText(context, "Producto creado exitosamente!", Toast.LENGTH_SHORT).show()
    }
}