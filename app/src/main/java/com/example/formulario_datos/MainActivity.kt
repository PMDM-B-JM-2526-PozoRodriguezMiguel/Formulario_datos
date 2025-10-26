package com.example.formulario_datos

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val plainTextNombre = findViewById<EditText>(R.id.editTextNombre)
        val plainTextApellidos = findViewById<EditText>(R.id.editTextApellidos)
        val seekBar = findViewById<SeekBar>(R.id.seekBarEdad)
        val textViewValor = findViewById<TextView>(R.id.textViewValor)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupPosiciones)
        val switch = findViewById<Switch>(R.id.switchSeguroMedico)
        val textViewSalida = findViewById<TextView>(R.id.textViewSalida)
        val buttonEnviar = findViewById<Button>(R.id.buttonEnviar)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            seekBar.min = 14
        }
        seekBar.max = 18

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewValor.text = "\nValor seleccionado: $progress"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        fun mostrarSeleccion() {
            //Establezco cuál es la opción que está seleccionada
            val selectedRadioButtonId = radioGroup.checkedRadioButtonId

            //Si hay alguna opción seleccionada
            if (selectedRadioButtonId != -1) {
                //Determino qué opción estoy seleccionando
                val selectedRadioButton = findViewById<RadioButton>(selectedRadioButtonId)
                //Escribo en una variable String la opción seleccionada
                val selectedOption = selectedRadioButton.text.toString()
                textViewSalida.append("\nPosición: $selectedOption")
            }
            //En caso contrario
            else {
                textViewSalida.append("\nNinguna opción seleccionada")
            }
        }
        fun pagaseguromedico(){
            if (switch.isChecked){
                textViewSalida.append("\nPaga seguro médico")
            } else{
                textViewSalida.append("\nNo paga seguro médico")
            }
        }

        buttonEnviar.setOnClickListener {
            textViewSalida.text=""
            textViewSalida.append("\nNombre ${plainTextNombre.text}")
            textViewSalida.append("\nApellidos ${plainTextApellidos.text}")
            mostrarSeleccion()
            pagaseguromedico()
            textViewSalida.append("\nEdad ${seekBar.progress}")

        }
    }
}
