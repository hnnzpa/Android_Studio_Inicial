package cat.hannita.activitat041

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import cat.hannita.activitat041.MainActivity.Companion.IMC_KEY

class ImcCalculatActivity : AppCompatActivity() {

    private lateinit var tvType: TextView
    private lateinit var tvResult: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btRecalculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_imc_calculat)
        val result = intent.extras?.getDouble(IMC_KEY) ?: -1.0
        initComponents()
        initUI(result)
        initListeners()
    }



    private fun initComponents(){
        tvType = findViewById(R.id.tvTypeIMC)
        tvResult = findViewById(R.id.tvIMC)
        tvDescription = findViewById(R.id.tvDescrResult)
        btRecalculate = findViewById(R.id.btRecalculate)
    }
    private fun initListeners() {
        btRecalculate.setOnClickListener { onBackPressed() }
    }
    private fun initUI(result: Double){
        tvResult.text = result.toString()
        when(result){
            in 0.00..18.50->{
                tvType.text = getString(R.string.Type_bajo_peso)
                tvDescription.text = getString(R.string.Desc_bajo_peso)
            }
            in 18.51..24.99->{
                tvType.text = getString(R.string.Type_normal_peso)
                tvDescription.text = getString(R.string.Desc_normal_peso)
            }
            in 25.00..29.99->{
                tvType.text =  getString(R.string.Type_alto_peso)
                tvDescription.text =  getString(R.string.Desc_alto_peso)
            }
            in 30.00..99.00->{
                tvType.text =  getString(R.string.Type_obesidad_peso)
                tvDescription.text =  getString(R.string.Desc_obesidad_peso)
            }
            else ->{
                tvType.text = getString(R.string.error)
                tvResult.text = getString(R.string.error)
                tvDescription.text = getString(R.string.error)
            }
        }
    }
}