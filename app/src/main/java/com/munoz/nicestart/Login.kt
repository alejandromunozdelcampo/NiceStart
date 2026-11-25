package com.munoz.nicestart

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val logo = findViewById<ImageView>(R.id.logo)
        val myanim = AnimationUtils.loadAnimation(this, R.anim.fadein)
        logo?.startAnimation(myanim)

        val mGirl = findViewById<ImageView>(R.id.girl)


        // USO DE GLIDE
//        mGirl?.let {
//            Glide.with(this)
//                .load("https://images.unsplash.com/photo-1489424731084-a5d8b219a5bb?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1974&q=80")
//                .transition(DrawableTransitionOptions.withCrossFade(1000))
//                .centerCrop()
//                .placeholder(ColorDrawable(ContextCompat.getColor(this, R.color.teal_200)))
//                .into(it)
//        }

//        // USO DE COIL
//        mGirl?.load("https://images.unsplash.com/photo-1489424731084-a5d8b219a5bb?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1974&q=80") {
//            crossfade(true)
//            crossfade(1000) // Duración de la transición
//            placeholder(R.color.teal_200) // Color o imagen de espera
//            error(android.R.drawable.stat_notify_error) // Imagen si falla la carga
//        }



    }

    // Method for Login button (referenced in XML android:onClick)
    fun openMain(v: View) {
        val intent = Intent(this@Login, Login::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        startActivity(intent)
    }

    // Method for Signup button (referenced in XML android:onClick)
    fun openSignup(v: View) {
        val intent = Intent(this@Login, Signup::class.java)
        startActivity(intent)
    }
}