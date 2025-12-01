package com.example.evaluacion3app.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "productos")
data class Producto(
    // ID interno para Room (evita conflictos si el SKU viene mal)
    @PrimaryKey(autoGenerate = true)
    val dbId: Int = 0,

    // Campos mapeados del JSON
    @SerializedName("sku") val sku: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("precio") val precio: Int? = null,
    @SerializedName("descripcion") val descripcion: String? = null,
    @SerializedName("imagen") val imagenUrl: String? = null,
    @SerializedName("categoria") val categoria: String? = null
)