package com.example.tic_tac_toeapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var backPressedTime: Long = 0
    private lateinit var toast: Toast

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Callback para manejar el botón atrás
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (backPressedTime + 2000 > System.currentTimeMillis()) {
                    toast.cancel()
                    finishAffinity() // Cierra toda la app
                } else {
                    // Muestra el mensaje indicando que vuelva a presionar atrás
                    toast = Toast.makeText(
                        this@MainActivity,
                        "Vuelve a presionar atrás para salir",
                        Toast.LENGTH_SHORT
                    )
                    toast.show()
                }
                // Actualiza el tiempo del último back presionado
                backPressedTime = System.currentTimeMillis()
            }
        })
    }

    // Función que se ejecuta al presionar el botón "Iniciar juego"
    fun nextScreen(view: View){
        val player1 = findViewById<EditText>(R.id.etPlayer1)
        val player2 = findViewById<EditText>(R.id.etPlayer2)

        // Valida que ambos campos no estén vacíos
        if (player1.text.toString().trim().isEmpty() || player2.text.toString().trim().isEmpty()) {
            Toast.makeText(this, "Ingrese el nombre de los jugadores", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(applicationContext, GameActivity2::class.java)
        // Pasa los nombres de los jugadores a la siguiente Activity
        intent.putExtra("player1", player1.text.toString())
        intent.putExtra("player2", player2.text.toString())

        startActivity(intent) // Inicia GameActivity2
    }



}