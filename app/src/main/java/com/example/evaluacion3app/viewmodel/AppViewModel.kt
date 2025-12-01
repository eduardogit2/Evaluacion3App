package com.example.evaluacion3app.viewmodel

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.evaluacion3app.data.BaseDeDatos
import com.example.evaluacion3app.data.RetrofitInstance
import com.example.evaluacion3app.model.Producto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = BaseDeDatos.getDatabase(application).productoDao()

    // Estado de la lista
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos = _productos.asStateFlow()

    // Navegación simple
    private val _irAListado = MutableStateFlow(false)
    val irAListado = _irAListado.asStateFlow()

    // Producto seleccionado para detalle
    private val _productoSeleccionado = MutableStateFlow<Producto?>(null)
    val productoSeleccionado = _productoSeleccionado.asStateFlow()

    fun resetNavegacion() { _irAListado.value = false }
    fun setProductoSeleccionado(p: Producto) { _productoSeleccionado.value = p }

    // 1. Cargar API
    fun cargarDesdeApi() {
        if (hayInternet()) {
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val datos = RetrofitInstance.api.obtenerProductos()
                    // Filtramos nulos críticos por seguridad
                    val validos = datos.filter { !it.nombre.isNullOrEmpty() }

                    withContext(Dispatchers.Main) {
                        _productos.value = validos
                        _irAListado.value = true
                        mostrarMensaje("Cargados desde API")
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) { mostrarMensaje("Error API: ${e.message}") }
                }
            }
        } else {
            mostrarMensaje("Sin conexión a Internet")
        }
    }

    // 2. Cargar BD Local
    fun cargarDesdeBd() {
        viewModelScope.launch(Dispatchers.IO) {
            if (dao.contar() > 0) {
                val datos = dao.obtenerTodo()
                withContext(Dispatchers.Main) {
                    _productos.value = datos
                    _irAListado.value = true
                    mostrarMensaje("Cargados desde Local")
                }
            } else {
                withContext(Dispatchers.Main) { mostrarMensaje("No hay datos locales almacenados") }
            }
        }
    }

    // 3. Guardar Local
    fun guardarLocal() {
        val lista = _productos.value
        if (lista.isNotEmpty()) {
            viewModelScope.launch(Dispatchers.IO) {
                dao.borrarTodo()
                dao.insertarTodo(lista)
                withContext(Dispatchers.Main) { mostrarMensaje("Datos guardados localmente") }
            }
        }
    }

    private fun hayInternet(): Boolean {
        val cm = getApplication<Application>().getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val net = cm.activeNetwork ?: return false
        val cap = cm.getNetworkCapabilities(net) ?: return false
        return cap.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun mostrarMensaje(msg: String) {
        Toast.makeText(getApplication(), msg, Toast.LENGTH_SHORT).show()
    }
}