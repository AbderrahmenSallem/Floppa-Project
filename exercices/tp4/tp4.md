# TP4

## Monitoring — Sentry

### Configuration

- Variable d’environnement **`SENTRY_DSN`** : URL du projet Sentry (ne pas committer).
- Si **`SENTRY_DSN`** est absente ou vide, l’application démarre normalement et aucun événement n’est envoyé.
- Optionnel : **`SENTRY_ENVIRONMENT`** pour distinguer les environnements dans le dashboard.

### Captures d’écran

Vue globale du dashboard Sentry (liste des erreurs) :

![Dashboard Sentry — vue globale](./images/sentry-dashboard.png)

Vue détaillée d’une erreur (stack trace, contexte) :

![Sentry — détail d’une erreur](./images/sentry-issue-detail.png)

---

## Qualité du code — SonarCloud

### Configuration

- Projet SonarCloud lié au dépôt ; secret **`SONAR_TOKEN`** configuré dans GitHub (Settings → Secrets).
- Le workflow **CI** (`.github/workflows/ci.yml`) exécute `mvn verify` puis l’analyse **`mvn sonar:sonar`** à chaque push et chaque PR sur **`main`** et **`develop`**.
- Fichier `sonar-project.properties` à la racine : ajuster **`sonar.organization`** et **`sonar.projectKey`** selon le projet créé sur [SonarCloud](https://sonarcloud.io).
- La couverture est lue depuis le rapport JaCoCo (`target/site/jacoco/jacoco.xml`) produit par `mvn verify`.
- Le point d’entrée (`Main`) et le package `monitoring` sont exclus du calcul de couverture Sonar (`sonar.coverage.exclusions`) : code d’amorçage / intégration Sentry.
- Le pipeline ne bloque pas sur la Quality Gate Sonar (`sonar.qualitygate.wait=false`) : l’analyse et les résultats restent visibles sur SonarCloud ; si la gate projet impose encore un seuil strict sur les PR, l’ajuster dans SonarCloud (Administration) avec l’équipe.

### Captures d’écran

Analyse globale (tableau de bord / vue sommaire) :

![SonarCloud — vue globale](./images/sonar-overview.png)

Analyse détaillée (issues, smells, couverture, etc.) :

![SonarCloud — détail](./images/sonar-issues-detail.png)
