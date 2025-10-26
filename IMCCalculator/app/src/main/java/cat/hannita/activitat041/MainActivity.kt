package cat.hannita.activitat041

import android.content.Intent
import android.icu.text.DecimalFormat
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.slider.RangeSlider

class MainActivity : AppCompatActivity() {

    private var isMaleSelected:Boolean = false
    private var isFemaleSelected:Boolean = true
    private var currentWeight:Int = 50
    private var currentHeight: Int = 120
    private var currentAge:Int = 18
    private lateinit var cvMale: CardView
    private lateinit var cvFemale: CardView
    private lateinit var tvHeight: TextView
    private lateinit var rsHeigth: RangeSlider
    private lateinit var tvWeight: TextView
    private lateinit var fabPlus: FloatingActionButton
    private lateinit var fabMinus: FloatingActionButton
    private lateinit var tvAge: TextView
    private lateinit var fabMinusA: FloatingActionButton
    private lateinit var fabPlusA: FloatingActionButton
    private lateinit var btCalculate: Button

    companion object{
        const val IMC_KEY = "IMC_result"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initComponents()
        initListeners()
        initUI()
    }

    fun initComponents(){
        cvMale = findViewById(R.id.cvMale)
        cvFemale = findViewById(R.id.cvFemale)
        tvHeight = findViewById(R.id.tvHeight)
        rsHeigth = findViewById(R.id.rsHeight)
        tvWeight = findViewById(R.id.tvWeight)
        fabPlus = findViewById(R.id.fabPlusW)
        fabMinus = findViewById(R.id.fabMinusW)
        tvAge = findViewById(R.id.tvAge)
        fabMinusA = findViewById(R.id.fabMinusA)
        fabPlusA = findViewById(R.id.fabPlusA)
        btCalculate = findViewById(R.id.btCalculate)
    }
    private fun initListeners() {
        cvMale.setOnClickListener{
            changeGender()
            setGenderColor()
        }
        cvFemale.setOnClickListener {
            changeGender()
            setGenderColor()
        }

        fabMinus.setOnClickListener {
            currentWeight--
            setWeight()
        }
        fabPlus.setOnClickListener {
            currentWeight++
            setWeight()
        }

        fabMinusA.setOnClickListener {
            currentAge--
            setAge()
        }

        fabPlusA.setOnClickListener {
            currentAge++
            setAge()
        }

        rsHeigth.addOnChangeListener {_, value, _ ->
            val df = DecimalFormat("#.##")
            currentHeight = df.format(value).toInt()
            tvHeight.text = currentHeight.toString()
        }

        btCalculate.setOnClickListener {
            val result = calculateIMC()
            navigateToCalculat(result)
        }
    }

    private fun setWeight(){
        tvWeight.text = currentWeight.toString()
    }
    private fun setAge(){
        tvAge.text = currentAge.toString()
    }
    private fun changeGender(){
        isMaleSelected = !isMaleSelected
        isFemaleSelected = !isFemaleSelected
    }
    private fun setGenderColor(){
        cvMale.setCardBackgroundColor(getBackgroundColor(isMaleSelected, R.color.cardMale, R.color.selectedMale))
        cvFemale.setCardBackgroundColor(getBackgroundColor(isFemaleSelected, R.color.cardFemale, R.color.selectedFemale))
    }

    private fun getBackgroundColor(isSelectedComponent:Boolean, noneSelectedColor: Int, colorSelected:Int):Int{
        val colorReference = if(isSelectedComponent){
           colorSelected
        }else {
            noneSelectedColor
        }
        return ContextCompat.getColor(this, colorReference)
    }
    private fun initUI() {
        setGenderColor()
        setWeight()
        setAge()
    }
    private fun calculateIMC(): Double {
        val df = DecimalFormat("#.##")
        val imc = currentWeight/(currentHeight.toDouble()/100*currentHeight.toDouble()/100)
        return df.format(imc).toDouble()
    }

    private fun navigateToCalculat(result : Double){
        val intent = Intent(this, ImcCalculatActivity::class.java)
        intent.putExtra(IMC_KEY, result)
        startActivity(intent)

    }
}


