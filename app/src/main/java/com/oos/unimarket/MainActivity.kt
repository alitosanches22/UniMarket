package com.oos.unimarket

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarLogin()
    }

    // 1. PANTALLA: LOGIN
    private fun mostrarLogin() {
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            mostrarInicio()
        }

        findViewById<TextView>(R.id.tvGoToRegister).setOnClickListener {
            mostrarRegistro()
        }
    }

    // 2. PANTALLA: REGISTRO
    private fun mostrarRegistro() {
        setContentView(R.layout.activity_registro)

        findViewById<Button>(R.id.btnRegistrarme).setOnClickListener {
            mostrarLogin()
        }

        findViewById<TextView>(R.id.tvBackToLogin).setOnClickListener {
            mostrarLogin()
        }
    }

    // 3. PANTALLA: INICIO
    private fun mostrarInicio() {
        setContentView(R.layout.activity_inicio)

        // Botón flotante (+) para ir a Publicar
        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            mostrarPublicar()
        }
        findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardLaptop).setOnClickListener {
            mostrarDetalle()
        }
    }

    // 4. PANTALLA: DETALLE DEL PRODUCTO
    private fun mostrarDetalle() {
        setContentView(R.layout.activity_detalle_producto)

        // Si presionas la flecha grande, regresa
        findViewById<android.widget.Button>(R.id.btnAtrasDetalle).setOnClickListener {
            mostrarInicio()
        }

        // RESPALDO: Si presionas cualquier parte de la barra de arriba, también regresa
        findViewById<android.view.View>(R.id.toolbarDetalle).setOnClickListener {
            mostrarInicio()
        }
    }

    // 5. PANTALLA: PUBLICAR PRODUCTO
    private fun mostrarPublicar() {
        setContentView(R.layout.activity_publicar_producto)

        findViewById<Button>(R.id.btnPublicar).setOnClickListener {
            mostrarInicio()
        }
    }
}