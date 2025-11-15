package cl.unab.inventarioapp.ui.retrofit

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import cl.unab.inventarioapp.data.remote.model.Producto
import cl.unab.inventarioapp.databinding.ItemProductoBinding
import cl.unab.inventarioapp.utils.toCLPFormat

class ProductoAdapter(
    private val items: MutableList<Producto> = mutableListOf(),
    private val onModificarClick: (Producto) -> Unit,
    private val onEliminarClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.VH>() {

    class VH(val binding: ItemProductoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val producto = items[position]
        holder.binding.tvId.text = "#${producto.id}"
        holder.binding.tvNombre.text = producto.nombre
        holder.binding.tvDescripcion.text = producto.descripcion
        holder.binding.tvCantidad.text = "Cant: ${producto.cantidad}"
        holder.binding.tvPrecio.text = producto.precio.toCLPFormat()

        holder.binding.btnModificar.setOnClickListener { onModificarClick(producto) }
        holder.binding.btnEliminar.setOnClickListener { onEliminarClick(producto) }
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newList: List<Producto>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }
}