package com.example.androidpassiveincomeutility;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity {

    private TextView tipTextView;
    private int currentIndex = 0;

    private final String[] tips = new String[] {
            "Planifie ta journée la veille pour démarrer plus vite demain.",
            "Commence par la tâche la plus importante avant de regarder tes mails.",
            "Coupe les notifications non essentielles pendant que tu te concentres.",
            "Fais une pause de 5 minutes toutes les 55 minutes de travail.",
            "Note tes idées dès qu'elles arrivent pour libérer ta mémoire.",
            "Trie ta to‑do en trois catégories : maintenant, plus tard, peut‑être.",
            "Automatise ce que tu répètes souvent (raccourcis, modèles, scripts).",
            "Fixe‑toi un objectif unique pour la journée plutôt qu'une liste infinie.",
            "Range ton espace de travail en 2 minutes à la fin de la journée.",
            "Utilise des deadlines réalistes mais visibles pour chaque mini‑tâche."
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tipTextView = findViewById(R.id.tipTextView);
        Button nextButton = findViewById(R.id.nextButton);
        AdView adView = findViewById(R.id.adView);

        // Initialisation du SDK Mobile Ads (AdMob).
        MobileAds.initialize(this, initializationStatus -> { });

        // Chargement d'une bannière test (ID de test fourni par Google).
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        // Affiche la première astuce.
        updateTip();

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex + 1) % tips.length;
                updateTip();
            }
        });
    }

    private void updateTip() {
        tipTextView.setText(tips[currentIndex]);
    }
}
