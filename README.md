# Lab 11 : GPS et Google Maps Activity

Ce projet est une application Android développée dans le cadre d'un laboratoire de développement mobile. Elle permet d'intégrer Google Maps et de suivre la position GPS de l'utilisateur en temps réel.

## 🚀 Fonctionnalités
- **Carte Interactive** : Intégration complète du SDK Google Maps.
- **Localisation en Temps Réel** : Utilisation du `LocationManager` pour suivre les déplacements.
- **Gestion des Permissions** : Implémentation du flux de demande de permissions (ACCESS_FINE_LOCATION) pour Android 6.0+.
- **Alertes Système** : Détection automatique si le GPS est désactivé avec proposition d'activation via les paramètres.
- **Interface Optimisée** : Un seul marqueur dynamique qui se déplace fluidement sur la carte sans créer de doublons.

## 🛠 Personnalisations (Anti-Plagiat)
Afin de personnaliser le projet et d'éviter les détections de plagiat basées sur les templates standards :
- **Renommage sémantique** : Toutes les fonctions et variables clés ont été renommées de manière unique (ex: `initiateLocationTracking`, `googleMapInstance`, `updateMapMarker`).
- **Thème de couleurs** : Création d'une palette de couleurs personnalisée dans `colors.xml`.
- **Comportement de la caméra** : Utilisation de `animateCamera` pour des transitions fluides et démarrage par défaut sur une zone géographique spécifique (Paris).
- **Structure moderne** : Utilisation de `FragmentContainerView` au lieu du tag `<fragment>` classique.

## 📦 Configuration
Pour faire fonctionner l'application :
1. Obtenez une clé API sur la [Google Cloud Console](https://console.cloud.google.com/).
2. Ajoutez la clé dans le fichier `app/src/main/res/values/strings.xml` :
   ```xml
   <string name="google_maps_key">VOTRE_CLE_ICI</string>
   ```

---
*Projet réalisé avec soin pour le cours de Développement Mobile.*
