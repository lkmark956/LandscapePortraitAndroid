package com.ejemplo.paisajepantalla

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class ActividadPrincipal : AppCompatActivity() {

    private lateinit var imagenProducto: ImageView
    private lateinit var textoNombreProducto: TextView
    private lateinit var textoPrecioProducto: TextView
    private lateinit var textoDescripcionProducto: TextView
    private lateinit var botonComprar: Button

    // Datos del producto (simulados)
    private val nombreProducto = "Portátil ProMax 15"
    private val precioProducto = "€ 1.299,99"
    private val descripcionProducto: String =
        "Procesador Intel Core i9 de 13.ª generación, 32 GB RAM DDR5, " +
        "SSD NVMe 1 TB, pantalla OLED 15,6\" 4K. " +
        "Batería de 86 Wh con autonomía de hasta 12 horas. " +
        "Teclado retroiluminado y lector de huella dactilar integrado."

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarVistas()
        cargarDatosProducto()
        configurarBotonComprar()
    }

    private fun inicializarVistas() {
        imagenProducto        = findViewById(R.id.imagenProducto)
        textoNombreProducto   = findViewById(R.id.textoNombreProducto)
        textoPrecioProducto   = findViewById(R.id.textoPrecioProducto)
        textoDescripcionProducto = findViewById(R.id.textoDescripcionProducto)
        botonComprar          = findViewById(R.id.botonComprar)
    }

    private fun cargarDatosProducto() {
        imagenProducto.setImageResource(R.drawable.ic_producto)
        textoNombreProducto.text   = nombreProducto
        textoPrecioProducto.text   = precioProducto
        textoDescripcionProducto.text = descripcionProducto
    }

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

