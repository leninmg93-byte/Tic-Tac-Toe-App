package com.example.tic_tac_toeapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GameActivity2 : AppCompatActivity() {

    lateinit var b1: Button
    lateinit var b2: Button
    lateinit var b3: Button
    lateinit var b4: Button
    lateinit var b5: Button
    lateinit var b6: Button
    lateinit var b7: Button
    lateinit var b8: Button
    lateinit var b9: Button
    // Botones del tablero
    lateinit var tvPlayer1: TextView
    lateinit var tvPlayer2: TextView
    // TextViews de los nombres de los jugadores

    lateinit var tvScoreplayer1: TextView
    lateinit var tvScoreplayer2: TextView
    // TextViews de los puntajes de los jugadores

    var currentPlayer:Int = 1
    // Jugador actual (1 = X, 2 = O)
    var scorePlayer1:Int = 0
    var scorePlayer2:Int = 0
    // Puntaje inicial de los jugadores
    var gameFinished: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game2)

        initUI() // tu método existente

        // Callback para botón atrás (solo muestra un mensaje, no cierra la app)
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Mostrar diálogo de confirmación
                showExitDialog()
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)
    }

    private fun showExitDialog() {
        // Crea un AlertDialog para confirmar si el usuario quiere salir
        AlertDialog.Builder(this)
            .setTitle("Salir de la partida")
            .setMessage("¿Quieres salir de la partida y volver a la página principal?")
            .setPositiveButton("Sí") { dialog, _ ->
                dialog.dismiss()
                // Redirige a MainActivity
                val intent = Intent(this, MainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            .setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
                Toast.makeText(this, "Continuando la partida…", Toast.LENGTH_SHORT).show()
            }
            .create()
            .show()
    }

    private fun initUI() {
        // Inicializar los botones del tablero
        b1 = findViewById(R.id.b1)
        b2 = findViewById(R.id.b2)
        b3 = findViewById(R.id.b3)
        b4 = findViewById(R.id.b4)
        b5 = findViewById(R.id.b5)
        b6 = findViewById(R.id.b6)
        b7 = findViewById(R.id.b7)
        b8 = findViewById(R.id.b8)
        b9 = findViewById(R.id.b9)

        // TextViews de jugadores
        tvPlayer1 = findViewById(R.id.tvPlayer1)
        tvPlayer2 = findViewById(R.id.tvPlayer2)
        tvScoreplayer1 = findViewById(R.id.tvScoreplayer1)
        tvScoreplayer2 = findViewById(R.id.tvScoreplayer2)

        // Nombres recibidos desde MainActivity
        tvPlayer1.text = intent?.extras?.getString("player1")
        tvPlayer2.text = intent?.extras?.getString("player2")

        // Inicializa partida
        nuevaPartida(tvPlayer1)
    }

    fun play(btn: View) {
        val myBtn: Button = btn as Button
        if(!gameFinished && myBtn.text.toString().isEmpty()){
            if (currentPlayer == 1){
                myBtn.text = "X"
                validateWinner(btn)
                currentPlayer = 2
                tvPlayer1.setTextColor(Color.GRAY)
                tvPlayer2.setTextColor(Color.BLACK)
            }else{
                myBtn.text = "O"
                validateWinner(btn)
                currentPlayer = 1
                tvPlayer1.setTextColor(Color.BLACK)
                tvPlayer2.setTextColor(Color.GRAY)
            }
        }
        // Si todos los botones están llenos y no hay ganador, es empate
        if (checkDraw()) {
            Toast.makeText(this, "¡Empate!", Toast.LENGTH_SHORT).show()
            gameFinished = true
        }

    }

    fun validateWinner(btn: View){


        if (validateCards(btn)) {

            if (currentPlayer == 1) {
                scorePlayer1++
                tvScoreplayer1.text = "$scorePlayer1"
                Toast.makeText(
                    applicationContext,
                    "${tvPlayer1.text} Ganaste!!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                scorePlayer2++
                tvScoreplayer2.text = "$scorePlayer2"
                Toast.makeText(
                    applicationContext,
                    "${tvPlayer2.text} Ganaste!!",
                    Toast.LENGTH_SHORT
                ).show()
            }
            gameFinished = true

        }

    }

    // Verifica si hay empate
    private fun checkDraw(): Boolean {
        val buttons = listOf(b1, b2, b3, b4, b5, b6, b7, b8, b9)
        return buttons.all { it.text.isNotEmpty() } && !gameFinished
    }

    // Valida las combinaciones de victoria
    private fun validateCards(btn: View): Boolean {
        var winner = false
        var b1Val = b1.text.toString().trim()
        var b2Val = b2.text.toString().trim()
        var b3Val = b3.text.toString().trim()
        var b4Val = b4.text.toString().trim()
        var b5Val = b5.text.toString().trim()
        var b6Val = b6.text.toString().trim()
        var b7Val = b7.text.toString().trim()
        var b8Val = b8.text.toString().trim()
        var b9Val = b9.text.toString().trim()

        when(btn.id ){
            b1.id-> {
                if(b1.text != "" &&
                    (b1Val == b2Val && b1Val == b3Val)
                    ||
                    (b1Val == b5Val && b1Val == b9Val)
                    ||
                    (b1Val == b4Val && b1Val == b7Val)
                    ) {
                    winner = true
                }
            }
            b2.id-> {
                if(b2.text != "" &&
                    (b2Val == b1Val && b2Val == b3Val)
                    ||
                    (b2Val.equals(b5Val)  && b2Val.equals(b8Val))
                ) {
                    winner = true
                }
            }
            b3.id-> {
                if(b3.text != "" &&
                    (b3Val == b1Val && b3Val == b2Val)
                    ||
                    (b3Val == b6Val && b3Val == b9Val)
                    ||
                    (b3Val == b5Val && b3Val == b7Val)
                ) {
                    winner = true
                }
            }
            b4.id-> {
                if(b4.text != ""&&
                    (b4Val == b1Val && b4Val == b7Val)
                    ||
                    (b4Val == b5Val && b4Val == b6Val)
                ) {
                    winner = true
                }
            }
            b5.id-> {
                if(b5.text!= "" &&
                    (b5Val == b1Val && b5Val == b9Val)
                    ||
                    (b5Val == b2Val && b5Val == b8Val)
                    ||
                    (b5Val == b3Val && b5Val == b7Val)
                    ||
                    (b5Val == b4Val && b5Val == b6Val)
                ) {
                    winner = true
                }
            }
            b6.id-> {
                if(b6.text!= "" &&
                    (b6Val == b3Val && b6Val == b9Val)
                    ||
                    (b6Val == b5Val && b6Val == b4Val)
                ) {
                    winner = true
                }
            }
            b7.id-> {
                if(b7.text!= "" &&
                    (b7Val == b1Val && b7Val == b4Val)
                    ||
                    (b7Val == b5Val && b7Val == b3Val)
                    ||
                    (b7Val == b8Val && b7Val == b9Val)
                ) {
                    winner = true
                }
            }
            b8.id-> {
                if(b8.text!= "" &&
                    (b8Val == b7Val && b8Val == b9Val)
                    ||
                    (b8Val == b5Val && b8Val == b2Val)
                ) {
                    winner = true
                }
            }
            b9.id-> {
                if(b9.text!= "" &&
                    (b9Val == b1Val && b9Val == b5Val)
                    ||
                    (b9Val == b3Val && b9Val == b6Val)
                    ||
                    (b9Val == b7Val && b9Val == b8Val)
                ) {
                    winner = true
                }
            }
            else -> winner = false

        }

        return winner
    }
    // Reinicia el tablero para una nueva partida
    fun nuevaPartida(view: View){
        // Limpia todos los botones
        b1.text = ""
        b2.text = ""
        b3.text = ""
        b4.text = ""
        b5.text = ""
        b6.text = ""
        b7.text = ""
        b8.text = ""
        b9.text = ""

        gameFinished = false

        currentPlayer = if (currentPlayer == 1) 2 else 1
        currentPlayer = if (scorePlayer1 == 0 && scorePlayer2 == 0) 1 else currentPlayer
        tvPlayer1.setTextColor(if (currentPlayer == 1) Color.BLACK else Color.GRAY)
        tvPlayer2.setTextColor(if (currentPlayer == 2) Color.BLACK else Color.GRAY)
    }



}