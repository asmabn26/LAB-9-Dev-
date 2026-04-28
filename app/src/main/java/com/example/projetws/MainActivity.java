/**
 * Activité principale du projet.
 * Sert de point d'entrée ou de conteneur de base pour l'application.
 * 
 * @author Développeur Android
 */
package com.example.projetws;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Activation du mode Edge-to-Edge pour une interface moderne
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        // Gestion des marges système (barre d'état et navigation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
