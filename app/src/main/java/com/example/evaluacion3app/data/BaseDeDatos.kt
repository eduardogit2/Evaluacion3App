package com.example.evaluacion3app.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.evaluacion3app.model.Producto

@Dao
interface ProductoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodo(productos: List<Producto>)

    @Query("SELECT * FROM productos")
    suspend fun obtenerTodo(): List<Producto>

    @Query("DELETE FROM productos")
    suspend fun borrarTodo()

    @Query("SELECT COUNT(*) FROM productos")
    suspend fun contar(): Int
}

@Database(entities = [Producto::class], version = 1, exportSchema = false)
abstract class BaseDeDatos : RoomDatabase() {
    abstract fun productoDao(): ProductoDao

    companion object {
        @Volatile
        private var INSTANCE: BaseDeDatos? = null

        fun getDatabase(context: Context): BaseDeDatos {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    BaseDeDatos::class.java,
                    "evaluacion3_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}