# TP 28 : Analyse Qualité avec SonarQube

## 🎯 Objectif
Ce projet sert de base pour l'analyse de qualité de code avec **SonarQube**. Il s'agit d'une application Maven simple avec des tests unitaires et un plugin JaCoCo pour la couverture de code.

## 🛠️ Structure
- **Langage** : Java 17
- **Build** : Maven
- **Tests** : JUnit 5
- **Couverture** : JaCoCo

## 🚀 Analyse SonarQube

1.  **Pré-requis** :
    - Un serveur SonarQube local ou distant accessible.
    - Token d'authentification généré.

2.  **Lancer l'analyse** :
    Exécutez la commande suivante à la racine du projet :
    ```bash
    mvn clean verify sonar:sonar \
      -Dsonar.projectKey=tp-28 \
      -Dsonar.host.url=http://localhost:9000 \
      -Dsonar.login=VOTRE_TOKEN
    ```

3.  **Vérifier le Dashboard** :
    Rendez-vous sur `http://localhost:9000/dashboard?id=tp-28` pour voir :
    - Les Code Smells (si présents).
    - La couverture de tests (Code Coverage).
    - La duplication.

## 📦 Qualité du Code
Le code a été conçu pour être propre (`Clean Code`) afin de valider le **Quality Gate** par défaut (A en maintenabilité, fiabilité, et sécurité).
