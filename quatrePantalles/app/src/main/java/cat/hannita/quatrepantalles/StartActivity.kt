package cat.hannita.quatrepantalles

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class StartActivity : AppCompatActivity() {

    private lateinit var btnConfirmar: Button
    private lateinit var lblNombreJugador: TextView
    private lateinit var inputNumeroJugador: EditText
    private lateinit var btnRegresar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.start)

        val nombreJugador = intent.extras?.getString("nombreUsuario")
        val numeroSecreto = (1..3).random()

        inputNumeroJugador = findViewById(R.id.input)
        btnConfirmar = findViewById(R.id.btnOk)
        btnRegresar = findViewById(R.id.btnTorna)
        lblNombreJugador = findViewById(R.id.nomUsuari)

        lblNombreJugador.text = nombreJugador

        btnConfirmar.setOnClickListener {
            var intentResultado = Intent(this, SuccessActivity::class.java)
            if (inputNumeroJugador.text.toString().toInt() != numeroSecreto) {
                intentResultado = Intent(this, ErrorActivity::class.java)
            }

            intentResultado.putExtra("nombreJugador", nombreJugador)
            intentResultado.putExtra("numeroJugador", inputNumeroJugador.text.toString().toInt())
            intentResultado.putExtra("numeroCorrecto", numeroSecreto)
            startActivity(intentResultado)
        }

        btnRegresar.setOnClickListener {
            val intentVolver = Intent(this, MainActivity::class.java)
            startActivity(intentVolver)
        }
    }
}