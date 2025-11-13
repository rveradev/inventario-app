package cl.unab.inventarioapp.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import cl.unab.inventarioapp.data.db.dao.ProductoDao
import cl.unab.inventarioapp.data.db.entity.Producto

@Database(entities = [Producto::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productoDao(): ProductoDao
    companion object {
        @Volatile
        private var INSTANCIA: AppDatabase? = null
        fun getDB(context: Context): AppDatabase {
            return INSTANCIA ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "inventario_app.db"
                ).build()
                INSTANCIA = instance
                instance
            }
        }
    }
}