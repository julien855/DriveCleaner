package com.drivecleaner

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 60, 40, 40)

        val title = TextView(this)
        title.text = "DriveCleaner"
        title.textSize = 26f

        val description = TextView(this)
        description.text = """
            Nettoyage du dossier Health Sync activités.

            Fichiers conservés :
            • GPX
            • TCX

            Les autres fichiers seront proposés
            à la suppression après vérification.
        """.trimIndent()
        description.textSize = 17f

        val button = Button(this)
        button.text = "Analyser le dossier Google Drive"

        button.setOnClickListener {
            description.text =
                "La connexion à Google Drive sera configurée à l'étape suivante."
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(button)

        setContentView(layout)
    }
}
