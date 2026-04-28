/**
 * Projet de gestion des étudiants via Web Services.
 * Cette classe gère l'interface d'ajout d'un nouvel étudiant.
 * 
 * @author Développeur Android
 * @version 1.0
 */
package com.example.projetws;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class AddEtudiant extends AppCompatActivity {

    // Déclaration des variables pour les composants UI
    private EditText inputNom;
    private EditText inputPrenom;
    private Spinner spinnerVille;
    private RadioButton radioHomme;
    private RadioButton radioFemme;
    private Button btnAjouter;

    // Gestionnaire de requêtes réseau Volley
    private RequestQueue fileRequetes;

    // URL du Web Service pour l'insertion
    private static final String URL_AJOUT = "http://10.0.2.2/projet26/ws/createEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Liaison avec le fichier de mise en page XML
        setContentView(R.layout.activity_add_etudiant);

        // Initialisation de l'interface et de la logique
        initialiserComposants();
        configurerListeners();
    }

    /**
     * Relie les variables Java aux éléments définis dans le XML.
     */
    private void initialiserComposants() {
        inputNom = findViewById(R.id.nom);
        inputPrenom = findViewById(R.id.prenom);
        spinnerVille = findViewById(R.id.ville);
        radioHomme = findViewById(R.id.m);
        radioFemme = findViewById(R.id.f);
        btnAjouter = findViewById(R.id.add);

        // Configuration du Spinner avec les données du fichier strings.xml
        ArrayAdapter<CharSequence> adapterVille = ArrayAdapter.createFromResource(
                this,
                R.array.villes,
                android.R.layout.simple_spinner_item
        );
        adapterVille.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerVille.setAdapter(adapterVille);

        // Instanciation de la file d'attente Volley
        fileRequetes = Volley.newRequestQueue(this);
    }

    /**
     * Définit les actions à effectuer lors des clics sur les boutons.
     */
    private void configurerListeners() {
        btnAjouter.setOnClickListener(v -> envoyerDonnees());
    }

    /**
     * Collecte les données saisies et les envoie au serveur via une requête POST.
     */
    private void envoyerDonnees() {
        String nom = inputNom.getText().toString().trim();
        String prenom = inputPrenom.getText().toString().trim();

        // Validation simple des champs obligatoires
        if (nom.isEmpty() || prenom.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir le nom et le prénom", Toast.LENGTH_SHORT).show();
            return;
        }

        if (spinnerVille.getSelectedItem() == null) {
            Toast.makeText(this, "Veuillez sélectionner une ville", Toast.LENGTH_SHORT).show();
            return;
        }

        String ville = spinnerVille.getSelectedItem().toString();

        // Création de la requête HTTP
        StringRequest requete = new StringRequest(
                Request.Method.POST,
                URL_AJOUT,
                response -> {
                    // Succès de l'opération
                    Log.d("SERVEUR_REPONSE", response);
                    Toast.makeText(this, "Ajout réussi sur le serveur", Toast.LENGTH_SHORT).show();
                    reinitialiserFormulaire();
                },
                erreur -> {
                    // Gestion des échecs réseau ou serveur
                    String details = construireMessageErreur(erreur);
                    Log.e("ERREUR_VOLLEY", details, erreur);
                    Toast.makeText(this, details, Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                // Construction des paramètres POST
                String genre = radioHomme.isChecked() ? "homme" : "femme";

                Map<String, String> donnees = new HashMap<>();
                donnees.put("nom", nom);
                donnees.put("prenom", prenom);
                donnees.put("ville", ville);
                donnees.put("sexe", genre);

                return donnees;
            }
        };

        // Ajout de la requête à la file d'attente pour exécution
        fileRequetes.add(requete);
    }

    /**
     * Analyse l'erreur Volley pour retourner un message compréhensible.
     */
    private String construireMessageErreur(VolleyError erreur) {
        if (erreur.networkResponse != null) {
            return "Erreur serveur HTTP : " + erreur.networkResponse.statusCode;
        }
        if (erreur.getCause() != null && erreur.getCause().getMessage() != null) {
            return "Erreur réseau : " + erreur.getCause().getMessage();
        }
        return "Connexion impossible avec le serveur local";
    }

    /**
     * Vide les champs après un ajout réussi.
     */
    private void reinitialiserFormulaire() {
        inputNom.setText("");
        inputPrenom.setText("");
        radioHomme.setChecked(true);
    }
}
