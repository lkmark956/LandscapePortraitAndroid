package com.ejemplo.paisajepantalla

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Actividad principal que muestra la ficha de un producto.
 * Los mismos IDs funcionan tanto en portrait como en landscape.
 */
class ActividadPrincipal : AppCompatActivity() {

    // Referencias a las vistas (IDs idénticos en ambos layouts)
    private lateinit var imagenProducto: ImageView
    private lateinit var textoNombreProducto: TextView
    private lateinit var textoPrecioProducto: TextView
    private lateinit var textoDescripcionProducto: TextView
    private lateinit var botonComprar: Button

    // Datos del producto (simulados)
    private val nombreProducto = "Portátil ProMax 15"
    private val precioProducto = "€ 1.299,99"
    private val descripcionProducto =
        "Procesador Intel Core i9 de 13ª generación, 32 GB RAM DDR5, " +
        "SSD NVMe 1 TB, pantalla OLED 15,6\" 4K. " +
        "Batería de 86 Wh con autonomía de hasta 12 horas. " +
        "Incluye teclado retroiluminado y lector de huella dactilar."

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarVistas()
        cargarDatosProducto()
        configurarBotonComprar()
    }

    /** Enlaza las variables con las vistas del layout activo (portrait o landscape). */
    private fun inicializarVistas() {
        imagenProducto        = findViewById(R.id.imagenProducto)
        textoNombreProducto   = findViewById(R.id.textoNombreProducto)
        textoPrecioProducto   = findViewById(R.id.textoPrecioProducto)
        textoDescripcionProducto = findViewById(R.id.textoDescripcionProducto)
        botonComprar          = findViewById(R.id.botonComprar)
    }

    /** Rellena las vistas con la información del producto. */
    private fun cargarDatosProducto() {
        imagenProducto.setImageResource(R.drawable.ic_producto)
        textoNombreProducto.text   = nombreProducto
        textoPrecioProducto.text   = precioProducto
        textoDescripcionProducto.text = descripcionProducto
    }

    /** Configura el listener del botón de compra. */
    private fun configurarBotonComprar() {
        botonComprar.setOnClickListener {
            Toast.makeText(
                this,
                getString(R.string.mensaje_compra, nombreProducto),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}

