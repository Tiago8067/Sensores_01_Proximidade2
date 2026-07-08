package com.example.sensores_01_proximidade.tiago_soares_22340

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.hardware.SensorEventListener
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity(), SensorEventListener {

    private lateinit var mSensorManager: SensorManager
    private lateinit var mSensor: Sensor
    private lateinit var imagem: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            setContentView(R.layout.main_activity)

            mSensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
            mSensor = mSensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)!!

            //se o tipo de sensor não existir, termina a App
            if(mSensor == null){
                finish()
            }

            imagem = findViewById(R.id.imagem)

        }
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.values[0] < mSensor.maximumRange) {
            imagem.setImageResource(R.drawable.perto)
        } else {
            imagem.setImageResource(R.drawable.longe)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()

        // -- O registo do Listener deverá ocorrer sempre dentro do método onResume
        //mSensorManager.registerListener(this, mSensor,SensorManager.SENSOR_DELAY_NORMAL)
        mSensorManager.registerListener(this, mSensor, SensorManager.SENSOR_DELAY_NORMAL)

        // -- É possível especificar o intervalo de verificação do sensor,
        // -- em milisegundos, quando é efetuado o registo do Listener
        // -- ex: mSensorManager.registerListener(this, mSensor, 2000)
    }

    override fun onPause() {
        super.onPause()

        // -- É importante libertar o listener para poupar bateria,
        // -- quando a App se encontra em "Pause"
        //mSensorManager.unregisterListener(this)
        //mSensorManager.unregisterListener(this)
        mSensorManager.unregisterListener(this)
    }
}