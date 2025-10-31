package cat.hannita.quatrepantalles

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class SuccessActivity : AppCompatActivity() {

    private lateinit var lblNombreJugador: TextView
    private lateinit var lblNumeroCorrecto: TextView
    private lateinit var lblNumeroJugador: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.success)

        val btnRegresar = findViewById<Button>(R.id.btnTorna)

        val nombreJugador = intent.getStringExtra("nombreJugador")
        val numeroJugador = intent.getIntExtra("numeroJugador", 0)
        val numeroCorrecto = intent.getIntExtra("numeroCorrecto", 0)

        lblNombreJugador = findViewById(R.id.nomUsuari)
        lblNumeroCorrecto = findViewById(R.id.nombreAEndevinar)
        lblNumeroJugador = findViewById(R.id.nombreEndevinat)

        lblNombreJugador.text = nombreJugador
        lblNumeroCorrecto.text = numeroCorrecto.toString()
        lblNumeroJugador.text = numeroJugador.toString()

        btnRegresar.setOnClickListener {
            val intentInicio = Intent(this, MainActivity::class.java)
            startActivity(intentInicio)
        }
    }
}