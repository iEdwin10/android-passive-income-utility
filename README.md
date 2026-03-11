# Android Passive Income Utility

Cette application Android est un petit utilitaire gratuit avec bannière publicitaire AdMob pour générer un peu de revenu passif.

## Fonctionnalité

- Affiche une astuce de productivité différente à chaque appui sur le bouton.
- Bannières publicitaires AdMob en bas de l'écran.
- Pas de backend, pas de compte obligatoire, aucune donnée personnelle collectée.

## Monétisation

L'application utilise une bannière AdMob (format BANNER), qui est le format le plus simple à intégrer pour débuter avec la pub in‑app.[web:9][web:15]

Actuellement le projet est configuré avec les identifiants de test fournis par Google pour les bannières afin que tu puisses tester en toute sécurité.[web:9][web:12] 

Pour passer en production, remplace dans le code :
- L'`APPLICATION_ID` AdMob dans le `AndroidManifest.xml`.
- L'`adUnitId` de la bannière dans `activity_main.xml`.

N’oublie pas aussi de créer l’application et les blocs de pub dans la console AdMob puis de respecter toutes les règles de Google Play.

## Stack technique

- Android (Java)
- Android Gradle Plugin 8.3.0 pour le module application.[web:28]
- SDK Google Mobile Ads `com.google.android.gms:play-services-ads:24.3.0` (branche 24.x, supportée et à jour en 2025).[web:20][web:29]

## Import dans Android Studio

1. Cloner ce dépôt :
   ```bash
   git clone https://github.com/iEdwin10/android-passive-income-utility.git
   ```
2. Ouvrir Android Studio → **Open an existing project** → sélectionner le dossier.
3. Laisser Android Studio télécharger les dépendances Gradle.
4. Brancher un téléphone Android ou démarrer un émulateur.
5. Lancer l'application depuis le bouton **Run**.

## Personnalisation facile

- Modifier la liste des astuces dans `MainActivity.java` (tableau `tips`).
- Changer les couleurs dans `res/values/colors.xml`.
- Adapter le texte dans `res/values/strings.xml`.

Aucune API externe n’est utilisée, donc très peu de risques de casse dans le temps. L’appli est conçue pour être installée puis oubliée (hors mises à jour éventuelles de conformité AdMob / Play Store).
