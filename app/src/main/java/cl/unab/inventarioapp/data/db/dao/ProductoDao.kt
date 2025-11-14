package cl.unab.inventarioapp.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import cl.unab.inventarioapp.data.db.entity.Producto

@Dao
interface ProductoDao {
    // Crear
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(producto: Producto)

    // Leer
    @Query("SELECT * FROM productos ORDER BY id ASC")
    suspend fun getAll(): List<Producto>

    // Leer un producto por ID
    @Query("SELECT * FROM productos WHERE id = :productoId")
    suspend fun getById(productoId: Int): Producto?

    // Actualizar
    @Update
    suspend fun update(producto: Producto)

    // Eliminar
    @Delete
    suspend fun delete(producto: Producto)

    // Eliminar un producto por ID
    @Query("DELETE FROM productos WHERE id = :productoId")
    suspend fun deleteById(productoId: Int)
}