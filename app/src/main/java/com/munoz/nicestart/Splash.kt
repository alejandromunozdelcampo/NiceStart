
package com.munoz.nicestart

import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import coil.load
import coil.size.Scale

class Splash : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Objeto sobre el que aplicaremos la animación
        val thunder: ImageView = findViewById(R.id.logosplash)

        // Cargamos la animación definida en el XML
        val myanim: Animation =
            AnimationUtils.loadAnimation(this, R.anim.shake)

        // Aplicamos la animación al logo
        thunder.startAnimation(myanim)

        // Imagen de fondo
        val mSea: ImageView = findViewById(R.id.backView)

        // Cargamos la imagen utilizando Coil
        mSea.load("https://images.unsplash.com/photo-1565214975484-3cfa9e56f914?ixlib=rb-1.2.1&auto=format&fit=crop&w=1482&q=80") {
            crossfade(1000)
            scale(Scale.FILL)
            placeholder(
                ColorDrawable(
                    ContextCompat.getColor(this@Splash, R.color.teal_200)
                )
            )
        }

        // Abrimos la aplicación después de 5 segundos
        openApp()
    }

    private fun openApp() {
        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this@Splash, Login::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }

            startActivity(intent)

        }, 5000)
    }
}

