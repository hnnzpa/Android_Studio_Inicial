package cat.hannita.quatrepantalles

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var lblFechaActual: TextView
    private lateinit var btnComenzar: Button
    private lateinit var inputNombreUsuario: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        lblFechaActual = findViewById(R.id.editTextDate)
        btnComenzar = findViewById(R.id.btnIniciar)
        inputNombreUsuario = findViewById(R.id.editText)

        btnComenzar.setOnClickListener {
            val nombreUsuario = inputNombreUsuario.text.toString()
            irAPantallaInicio(nombreUsuario)
        }

        val formatoFecha = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
        val fechaHoy = formatoFecha.format(Date())
        lblFechaActual.text = fechaHoy

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { vista, insets ->
            val bordesSistema = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(bordesSistema.left, bordesSistema.top, bordesSistema.right, bordesSistema.bottom)
            insets
        }
    }

    private fun irAPantallaInicio(nombreUsuario: String) {
        val intent = Intent(this, StartActivity::class.java)
        intent.putExtra("nombreUsuario", nombreUsuario)
        startActivity(intent)
    }
}
