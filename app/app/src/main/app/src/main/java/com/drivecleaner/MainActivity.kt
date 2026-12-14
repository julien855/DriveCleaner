package com.drivecleaner

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val texte = TextView(this)
        texte.text = "DriveCleaner fonctionne !"
        texte.textSize = 24f
        texte.setPadding(40, 60, 40, 40)

        setContentView(texte)
    }
}
