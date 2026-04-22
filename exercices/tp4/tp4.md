# Exercices - TP4

## Planification du travail :
Nous suivons une méthodologie agile stricte avec :

- **Découpage verticale** : 
Les fonctionnalités sont découpées en petites unités complètes (vertical slices) apportant de la valeur utilisateur. Chaque story inclut toutes les couches nécessaires (API, logique métier, persistance, tests), ce qui permet d’obtenir rapidement un produit fonctionnel à chaque itération, conformément à une approche incrémentale.

- **Branches dédiées** : 
Chaque fonctionnalité ou correction est développée dans une branche Git distincte afin d’isoler les changements. Cela permet un développement parallèle sans interférence entre les membres de l’équipe et facilite la gestion de configuration et des changements (merge, review, historique).

- **TDD partiel** : 
Les tests unitaires sont écrits avant ou pendant l’implémentation afin de valider rapidement le comportement du code. Cette approche améliore la qualité du logiciel.

## Github Project: Tableau Kanban

![Github Project](./images/tp4-project.png)


## Milestone

 ![Milestone TP4](./images/tp4-milestone.png)

## Issues (3 minimum)

### Issue 1: Open Source — Préparation du projet et mise en place des pratiques #73


![Issue 1](./images/tp4-issue-1.png)

### Issue 2: Implémentation des stories et consolidation des tests #72

![Issue 2](./images/tp4-issue-2.png)

### Issue 3: Sécurité — Analyse des vulnérabilités et pratiques sécurisées #80

![Issue 3](./images/tp4-issue-3.png)

## Pull Requests (3 minimum)

### PR 1: Ajout de l’historique des offres reçues par produit #84

![PR 1 - Overview](./images/tp4-pr-1.png)

### PR 2: Ajout de la gestion des produits favoris pour les acheteurs #83

![PR 2 - Overview](./images/tp4-pr-2.png)

### PR 3: Refactor architecture layers for TP4 #82

![PR 3 - Overview](./images/tp4-pr-3.png)

## Arbre de commits

![Arbre de commits](./images/tp4-git-graph-1.png)
![Arbre de commits](./images/tp4-git-graph-2.png)
![Arbre de commits](./images/tp4-git-graph-3.png)
![Arbre de commits](./images/tp4-git-graph-4.png)
![Arbre de commits](./images/tp4-git-graph-5.png)

**Convention utilisée** :  
`feat:`, `fix:`, `docs:`, `style:`, `refactor:`

## Processus

1) Décrivez **deux problématiques** liées à votre processus et proposez **deux plans distincts par problématique** pour les résoudre. Soyez constructifs dans vos critiques et évitez d'attribuer la faute à une personne ou un groupe en particulier.

### Problématique 1 : Difficulté à garder les branches synchronisées

Pendant le projet, il nous est arrivé de travailler sur des branches qui n’étaient pas toujours à jour avec la branche principale de développement. Quand plusieurs personnes modifiaient des fichiers similaires, cela créait parfois des conflits ou des différences entre le code local et le code sur GitHub. Cela nous a fait perdre du temps, surtout lorsqu’il fallait refaire ou déplacer des changements pour les remettre sur une branche propre.

**Plan de résolution proposé :**  
Pour éviter ce problème, nous pourrions prendre l’habitude de faire des mises à jour plus régulières de nos branches avec la branche de développement. Avant de commencer une tâche ou avant d’ouvrir une PR, il faudrait vérifier l’état de la branche avec `git status`, récupérer les changements récents et lancer les tests. Nous pourrions aussi garder les branches plus petites et les merger plus rapidement pour éviter qu’elles restent ouvertes trop longtemps.

**Deuxième plan de résolution :**  
Nous pourrions également renforcer l’utilisation de l’intégration continue en exigeant que chaque branche soit synchronisée avec la branche principale avant le merge (via un rebase ou merge obligatoire). De plus, instaurer une règle d’équipe comme « intégrer au moins une fois par jour » permettrait de réduire les écarts entre les branches et d’éviter un “integration hell”.

---

### Problématique 2 : Couverture et régularité des tests insuffisantes

Même si nous avons appliqué du TDD partiel, les tests n’étaient pas toujours écrits de manière systématique. Certaines fonctionnalités étaient implémentées rapidement sans tests complets, ce qui a entraîné des régressions ou des bugs détectés tardivement.

**Plan de résolution proposé :**  
Nous pourrions rendre obligatoire l’écriture de tests unitaires pour chaque nouvelle fonctionnalité ou correction de bug. Les tests devraient couvrir les cas normaux, les cas limites et les erreurs possibles afin de garantir le bon comportement du code. Cela permettrait de détecter les problèmes plus tôt et d’améliorer la qualité globale du logiciel.

**Deuxième plan de résolution :**  
Nous pourrions intégrer des règles dans le pipeline CI (ex : refus du merge si certains tests échouent ou si la couverture de tests est insuffisante). En complément, adopter une culture de responsabilité collective où chaque membre vérifie les tests lors des revues de code permettrait d’assurer une meilleure discipline et une qualité constante du produit.

2) Décrivez la démarche que vous avez entreprise pour intégrer de nouveaux outils technologiques. Quelles étaient les étapes du processus? 
Comment avez-vous réagi aux différents bogues? Avez-vous exploré ces outils à l'aide de tests unitaires ou manuels? Qu'avez-vous appris grâce à cette démarche?

**Étapes du processus :**

Pour intégrer de nouveaux outils ou de nouvelles pratiques, nous avons généralement commencé par analyser ce qui existait déjà dans le projet, les workflows GitHub Actions. Ensuite, nous avons ajouté la configuration nécessaire, puis nous avons testé localement avec Maven. Par exemple, nous avons utilisé des commandes comme `mvn test`, `mvn spotless:check` et `mvn spotless:apply` pour vérifier que les changements respectaient les règles du projet. Une fois que tout fonctionnait localement, les changements pouvaient être poussés sur GitHub pour être validés par la CI.


**Réaction face aux bogues :**

Quand un bogue ou une erreur apparaissait, nous avons essayé de partir du message d’erreur pour détecter le problème , on vérifie l’état du dépôt, les fichiers touchés et les tests concernés. Ensuite, nous corrigions le problème de façon ciblée et nous relancions les commandes Maven pour confirmer que la correction fonctionnait.


**Leçons apprises :**

Nous avons appris qu’il est important de valider souvent son travail, même pour des changements qui semblent simples. Un petit refactor ou un changement d’import peut avoir des effets sur plusieurs tests. Nous avons aussi appris que les outils comme Maven, Spotless et la CI sont utiles pour détecter rapidement les erreurs, mais qu’ils doivent être utilisés régulièrement pour être vraiment efficaces.


3) Quels sont les **bons coups** de votre équipe? De quelles réalisations êtes-vous fiers? Nommez-en **trois**.

- **Amélioration de la couverture de tests :** nous avons ajouté et consolidé plusieurs tests, ce qui nous a permis de détecter plus rapidement les régressions et de valider les fonctionnalités importantes.

- **Architecture plus claire :** nous avons porté attention à la séparation entre l’API, la logique applicative, le domaine et la persistance. Cela rend le projet plus facile à comprendre et à maintenir.

- **Meilleure organisation du travail :** nous avons utilisé des issues, des branches, des PR et des reviews pour mieux suivre l’avancement et garder une trace des décisions prises pendant le projet.


4) Quel **conseil** donneriez-vous aux prochains étudiants qui devront réaliser ce projet?

Nous leur conseillerions de ne pas attendre la fin pour organiser le dépôt et remplir la documentation. Le projet demande beaucoup de traces GitHub, de tests et de justification. C’est beaucoup plus simple de les faire au fur et à mesure plutôt que d’essayer de tout reconstruire à la fin. Nous leur conseillerions aussi de garder les branches petites et de lancer les tests avant chaque PR.


5) Quels apprentissages, astuces ou techniques acquis lors de ce projet pensez-vous pouvoir réutiliser plus tard? 
Décrivez-en **au moins deux**. Il peut s'agir d'apprentissages techniques, pratiques, liés au travail

- **Utilisation de Maven et des outils de validation :** nous avons appris à utiliser Maven pour lancer les tests, vérifier le formatage et valider le projet avant de pousser du code. C’est une habitude qu’on pourra réutiliser dans d’autres projets Java.

- **Travail avec branches et PR :** nous avons mieux compris l’importance de faire des branches dédiées, d’écrire des commits clairs et de passer par des PR pour obtenir une review. Cela rend le travail d’équipe plus organisé et réduit les risques d’intégrer du code non validé.
 


## Outils d'analyses de code

### Qualité du code — SonarCloud

#### Configuration

- Projet SonarCloud lié au dépôt ; secret **`SONAR_TOKEN`** configuré dans GitHub (Settings → Secrets).
- Le workflow **CI** (`.github/workflows/ci.yml`) exécute `mvn verify` puis l’analyse **`mvn sonar:sonar`** à chaque push et PR sur **`main`** et **`develop`**.
- Fichier `sonar-project.properties` à la racine : ajuster **`sonar.organization`** et **`sonar.projectKey`** selon le projet créé sur [SonarCloud](https://sonarcloud.io).
- La couverture est lue depuis le rapport JaCoCo (`target/site/jacoco/jacoco.xml`) produit par `mvn verify`.
- Le point d’entrée (`Main`) et le package `monitoring` sont exclus du calcul de couverture Sonar (`sonar.coverage.exclusions`) : code d’amorçage / intégration Sentry.
- Le pipeline ne bloque pas sur la Quality Gate Sonar (`sonar.qualitygate.wait=false`) : l’analyse et les résultats restent visibles sur SonarCloud ; si la gate projet impose encore un seuil strict sur les PR, l’ajuster dans SonarCloud (Administration) avec l’équipe.

#### Captures d’écran

Analyse globale (tableau de bord / vue sommaire) :

![SonarCloud — vue globale](./images/sonar-overview.png)

Analyse détaillée (issues, smells, couverture, etc.) :

![SonarCloud — détail](./images/sonar-issues-detail.png)

---

## Requis architecturaux

### Diagramme
![Diagramme d’architecture TP4](./images/Diagramme_architecture.tp4.png)

**Outils utilisés :**

Le diagramme a été réalisé à partir de la structure du projet et des classes principales du TP4. Il illustre les couches API, Application, Domaine et Infrastructure ainsi que les dépendances entre les ressources, services, repositories et entités.


### Décrire les rôles de classes principales :

### Couche API

#### HealthResource
**Rôle :** Vérifier l'état de santé du service.

**Responsabilités :**

- **reçoit** GET /health.
- **retourne** un `HealthResponse` indiquant l'état du système.

#### SellerResource
**Rôle :** Ressource REST pour la gestion des vendeurs.

**Responsabilités :**

- **reçoit** POST /sellers (`CreateSellerRequest`) et GET /sellers/{sellerId}.
- **utilise** `SellerAssembler` pour convertir la requête en `SellerDto`.
- **utilise** `SellerServiceImpl` pour créer / récupérer un vendeur.
- **utilise** `SellerResponseAssembler` pour construire la réponse détaillée (`SellerResponse`).

#### ProductResource
**Rôle :** Ressource REST centrale pour les produits, les offres et les favoris sur produit.

**Responsabilités :**

- **reçoit** POST /products (header X-Seller-Id, body `CreateProductRequest`).
- **reçoit** GET /products et GET /products/{productId}.
- **reçoit** POST /products/{productId}/offers et POST /products/{productId}/sell.
- **reçoit** GET /products/{productId}/offers/history.
- **reçoit** POST /products/{productId}/favorites et DELETE /products/{productId}/favorites.
- **utilise** `ProductAssembler`, `OfferAssembler` et `ProductFilterMapper`.
- **délègue** la logique à `ProductServiceImpl`, `OfferServiceImpl` et `FavoriteServiceImpl`.
- **retourne** `ProductsResponse`, `ProductWithDetailsResponse`, `OffersHistoryResponse` et les statuts HTTP appropriés.

#### BuyerResource
**Rôle :** Ressource REST pour la consultation des favoris d'un acheteur.

**Responsabilités :**

- **reçoit** GET /buyers/{username}/favorites.
- **utilise** `FavoriteServiceImpl` pour récupérer la liste des produits favoris.
- **retourne** une `FavoritesResponse`.

#### Mappers d'exceptions
(`ProductExceptionMapper`, `SellerExceptionMapper`, `OfferExceptionMapper`, `FavoriteExceptionMapper`, `UnhandledThrowableMapper`, mappers de requêtes) **Rôle :** Adapter les exceptions métier/application au protocole HTTP.

**Responsabilités :**

- **capturent** les exceptions du domaine/application.
- **retournent** un `ApiErrorResponse` avec un code HTTP cohérent (400, 404, 409, 500, etc.).
- **reportent** les erreurs serveur via le module de monitoring (`ErrorReporting`) lorsque pertinent.

### Couche Application

#### SellerServiceImpl
**Rôle :** Service métier pour la gestion des vendeurs.

**Responsabilités :**

- **valide** l'âge via `SellerValidator`.
- **crée** les entités `Seller` via `SellerFactory`.
- **utilise** `SellerRepository` pour persister / récupérer les vendeurs.
- **utilise** `ProductRepository` et `OfferRepository` pour enrichir les vues vendeur.

#### ProductServiceImpl
**Rôle :** Service métier pour la gestion des produits, du filtrage et de l'historique des offres.

**Responsabilités :**

- **valide** les règles de création produit (prix minimum) via `ProductValidator`.
- **valide** l'existence vendeur via `SellerValidator`.
- **utilise** `ProductRepository` pour créer / lire / filtrer les produits.
- **utilise** `SellerRepository` et `OfferRepository` pour construire les résumés (`ProductSummaryDto`).
- **gère** le cas d'usage GET /products/{productId}/offers/history (vérifications d'accès vendeur + mapping en `OfferHistoryItemDto`).

#### OfferServiceImpl
**Rôle :** Service métier pour la création et l'acceptation d'offres.

**Responsabilités :**

- **valide** les règles d'offre via `OfferValidator` (montant, taille du message, unicité par acheteur/produit).
- **valide** l'état du produit via `ProductValidator`.
- **valide** l'existence vendeur via `SellerValidator` lors de l'acceptation.
- **utilise** `OfferRepository` pour persister les offres et marquer l'offre gagnante.
- **utilise** `ProductRepository` pour marquer le produit comme vendu lors de l'acceptation.

#### FavoriteServiceImpl
**Rôle :** Service métier pour la gestion des produits favoris d'un acheteur.

**Responsabilités :**

- **valide** l'existence produit via `ProductValidator`.
- **valide** les règles favoris via `FavoriteValidator` (déjà présent / absent).
- **utilise** `FavoriteRepository` pour ajouter / retirer / lister les favoris.
- **utilise** `ProductRepository`, `SellerRepository` et `OfferRepository` pour construire les vues détaillées (`ProductSummaryDto`) des favoris.

#### Assemblers et mappers applicatifs/API
(`SellerAssembler`, `SellerResponseAssembler`, `ProductAssembler`, `OfferAssembler`, `ProductFilterMapper`) **Rôle :** Mapper entre structures HTTP, DTOs applicatifs et objets de domaine.

**Responsabilités :**

- **CreateSellerRequest** -> `SellerDto`
- **CreateProductRequest** (+ sellerId) -> `ProductDto`
- **CreateOfferRequest** -> `OfferDto`
- **Query params produits** -> `ProductFilterDto`
- **SellerService** -> `SellerResponse`
- **centraliser** le mapping et limiter le couplage entre API et logique métier.

### Couche Entities (Domaine)

#### Seller
**Rôle :** Représente un vendeur dans le domaine.

#### Product
**Rôle :** Représente un produit mis en vente.

**Responsabilités :**

- **porte** les données métier (titre, description, prix, vendeur, date, état vendu/non vendu).
- **référence** une `ProductCategory`.

#### Offer
**Rôle :** Représente une offre faite sur un produit.

**Responsabilités :**

- **porte** les informations d'offre (montant, message, acheteur, produit, date).
- **porte** l'état gagnante/en attente via le flag winner.

#### ProductCategory
**Rôle :** Enumération des catégories métier de produit.


#### Exceptions métier
(`sellerexceptions`, `productexceptions`, `offerexceptions`, `favoriteexceptions`) **Rôle :** Représenter explicitement les violations de règles métier.

### Couche Infrastructure

#### Contrats de repository
- `SellerRepository`
- `ProductRepository`
- `OfferRepository`
- `FavoriteRepository`

**Rôle :** Définir les contrats d'accès aux données, indépendamment du stockage.

#### Implémentations locales (in-memory)
- `SellerRepositoryLocal`
- `ProductRepositoryLocal`
- `OfferRepositoryLocal`
- `FavoriteRepositoryLocal`

**Rôle :** Implémenter les contrats repository pour un stockage en mémoire (tests / exécution locale).

#### Implémentations Mongo
- `SellerRepositoryMongo`
- `ProductRepositoryMongo`
- `OfferRepositoryMongo`

**Rôle :** Implémenter les contrats de persistance MongoDB pour vendeurs, produits et offres.

#### Entités de persistance Mongo
- `SellerEntity`
- `ProductEntity`
- `OfferEntity`

**Rôle :** Représenter le schéma de persistance Morphia côté Mongo.

#### DependencyBinder
**Rôle :** Configurer l'injection de dépendances (validators, services, repositories) selon le mode de persistance.

**Responsabilités :**

- **bind** les validators et services en singleton.
- **sélectionne** les repositories Mongo ou in-memory selon la propriété système `persistence`.
- **construit** la connexion Morphia si `persistence=mongo`.
- **conserve** les favoris en repository local (`FavoriteRepositoryLocal`) même en mode Mongo.

### Choix d'architecture :

**Architecture en couches**

**Le projet suit une architecture claire en 4 couches :**

- API : exposition HTTP et contrats d'échange.
- Application : orchestration des cas d'usage métier.
- Entities : coeur métier, règles et exceptions.
- Infrastructure : persistance et détails techniques (in-memory / Mongo, DI).

**Ce découpage améliore :**

- la lisibilité (responsabilités séparées),
- la testabilité (services et validateurs testables isolément),
- la maintenabilité (changement de stratégie de persistance sans impacter les routes HTTP).

**Evolutions architecturales TP4 vs TP3 :**

- ajout du sous-système Favoris (`BuyerResource`, `FavoriteServiceImpl`, `FavoriteRepository`, `FavoriteValidator`, `FavoriteExceptionMapper`).
- ajout du cas d'usage Historique des offres par produit (`GET /products/{productId}/offers/history`) dans `ProductServiceImpl`.
- regroupement des endpoints d'offres et favoris directement dans `ProductResource`.
- couverture de persistance partielle : vendeurs/produits/offres supportent Mongo, les favoris restent en mémoire.

**Dépendances et couplage**

- Les services applicatifs dépendent de plusieurs repositories (`SellerRepository`, `ProductRepository`, `OfferRepository`, `FavoriteRepository`) pour des cas d'usage transverses.
- Ce choix est cohérent pour le TP, mais augmente le couplage inter-agrégats et sera à surveiller si le domaine continue de grossir.

## Outils de métrique:

![Outils de métrique — capture](./images/outils_metriques1.tp4.png)

## Outils d'intelligence artificielle

#### 1) Avez-vous utilisé, dans le cadre du cours, du projet ou à titre personnel, un outil d’intelligence artificielle (ex. : ChatGPT, Copilot, Claude, Cursor, etc.) pour vous aider à programmer?
- Si **oui**, lequel et comment l’avez-vous utilisé? (ex. : amélioration de la qualité du code, exploration, résolution de bogues, etc.).
- Si **non**, quelles raisons vous ont empêché d’en utiliser un?
##### Réponse :
Oui, nous avons utilisé **ChatGPT** et **Claude** tout au long du projet. Ces outils nous ont principalement servi à améliorer la qualité du code : ils nous permettaient d’obtenir des suggestions de refactoring, de vérifier la cohérence de notre logique et de repérer des bogues potentiels avant même d’exécuter les tests. Nous les avons également utilisés pour comparer différentes approches architecturales — par exemple, pour évaluer les compromis entre différents patterns de conception dans le contexte d’une API REST en Java. Cette double utilisation (ChatGPT et Claude) nous a permis de croiser les réponses et de prendre des décisions plus éclairées.


#### 2)En vous basant sur votre expérience dans ce projet, quel est le principal avantage de l’IA pour le développement logiciel? Expliquez en quelques phrases.
##### Réponse :
Le principal avantage que nous avons constaté est l’**accélération de la prise de décision technique**. Face à un choix d’architecture ou à un bug difficile à cerner, l’IA offre rapidement plusieurs pistes de réflexion documentées, ce qui réduit considérablement le temps passé à chercher dans la documentation ou à tâtonner. Elle agit comme un collaborateur disponible à tout moment, capable d’expliquer des concepts complexes et d’adapter ses réponses au contexte précis du projet.


#### 3) Quels risques concrets avez-vous observés (ou pourriez-vous anticiper) en utilisant l’IA dans un projet comme celui-ci?
##### Réponse :
Le risque principal que nous avons observé est la **confiance aveugle envers les suggestions de l’IA**. Il nous est arrivé que des réponses semblent correctes en surface mais introduisent des incohérences avec le reste du code ou ne respectent pas les conventions établies dans notre projet. Un autre risque est la **dépendance** : à force d’utiliser l’IA pour débloquer des situations, on peut perdre le réflexe de comprendre profondément un problème avant de chercher une solution. Enfin, l’IA peut générer du code fonctionnel mais non sécurisé, notamment sur des aspects comme la validation des entrées ou la gestion des exceptions.


#### 4) Selon vous, aura-t-on toujours besoin de spécialistes en développement logiciel malgré cette technologie? Justifiez votre réponse.
##### Réponse :
Oui, absolument. L’IA est un outil puissant, mais elle ne remplace pas le jugement d’un ingénieur expérimenté. Elle ne comprend pas le contexte métier d’un projet, ne prend pas de responsabilité sur les décisions d’architecture, et ne peut pas anticiper les besoins futurs d’un système. Les spécialistes restent indispensables pour cadrer les problèmes, valider les solutions proposées par l’IA, assurer la sécurité et la maintenabilité du code, et gérer la complexité humaine des projets. L’IA augmente la productivité des développeurs — elle ne les remplace pas.

# Sécurité Logicielle

## Analyse des dépendances
Dans ce projet, l’analyse des dépendances est réalisée via GitHub Dependabot. Cet outil scanne automatiquement les dépendances définies dans le fichier pom.xml (Maven), ainsi que les dépendances transitives, afin d’identifier les vulnérabilités connues (CVE).

Dependabot génère des alertes de sécurité dans l’onglet Security du dépôt GitHub et propose automatiquement des pull requests permettant de mettre à jour les librairies vers une version corrigée lorsqu’un correctif est disponible.

Un exemple détecté est une vulnérabilité de type XXE (XML External Entity) sur la librairie org.assertj:assertj-core, qui peut être corrigée en mettant à jour la version vers 3.27.7.

---
## Analyse automatique du code et CI/CD

### 1. Objectif
L’objectif de cette étape est d’intégrer une analyse automatique au pipeline CI/CD afin de détecter des vulnérabilités potentielles dès les phases de développement. Cela permet de repérer rapidement des problèmes liés aux dépendances ou aux mauvaises pratiques de programmation, avant que le code ne soit fusionné ou déployé.

Cette approche s’inscrit dans une logique DevSecOps, où la sécurité est intégrée directement dans le processus de développement et non traitée uniquement en fin de projet.

---

### 2. Intégration au pipeline CI
L’analyse est automatisée grâce à GitHub Actions et à Dependabot.

Dependabot est configuré via le fichier .github/dependabot.yml
Les analyses sont exécutées automatiquement et génèrent des alertes dès qu’une vulnérabilité est identifiée
Dependabot peut également proposer automatiquement des pull requests pour corriger les dépendances vulnérables

Une tentative d’intégration de CodeQL a également été réalisée via un workflow GitHub Actions (.github/workflows/codeql.yml). Cependant, GitHub CodeQL nécessite l’activation de GitHub Advanced Security, qui n’est pas disponible sur ce dépôt (fonctionnalité payante pour les dépôts privés). Par conséquent, seules les analyses Dependabot ont pu être utilisées pour ce TP.

---

## 4. Preuves d’analyse automatique : captures d’écran
![Dependabot - vulnérabilité #1](./images/tp4-securite-analyse-1.png)
![Dependabot - vulnérabilité #2](./images/tp4-securite-analyse-2.png)
---


---
## Pratiques sécuritaires

### Gestion des secrets
- Aucun secret hardcodé : `SENTRY_DSN`, `MONGO_CLUSTER_URL`, `MONGO_DATABASE`, `PORT`, `SONAR_TOKEN` sont lus depuis les variables d'environnement
- `SentryBootstrap` vérifie que `SENTRY_DSN` est non vide avant d'initialiser (pas de crash si absent)
- `SONAR_TOKEN` et `GITHUB_TOKEN` passent par les secrets GitHub Actions (jamais en clair dans le code)
- `.gitignore` exclut `.env`, `secrets/`, `credentials.json`, `*.pem`, `*.key`, `*.cert`

### Validation des entrées
- Annotations Jakarta Bean Validation sur toutes les requêtes API : `@Valid`, `@NotBlank`, `@NotNull`
- Header `X-Buyer-Username` protégé avec `@NotBlank`
- `ProductFilterMapper` valide et rejette les paramètres de query invalides (prix négatifs, catégorie inconnue, plage min > max)

### Gestion des erreurs centralisée
- Exception mappers dédiés par domaine : `ProductExceptionMapper`, `SellerExceptionMapper`, `OfferExceptionMapper`, `FavoriteExceptionMapper`
- `UnhandledThrowableMapper` capte toutes les exceptions non prévues pour éviter d'exposer des stack traces au client

### Monitoring en production
- Sentry (`io.sentry:sentry:7.19.0`) intégré pour capturer les erreurs runtime
- Sentry activé uniquement si `SENTRY_DSN` est présent — aucune dépendance bloquante si absent

### Analyse de qualité en CI
- SonarCloud déclenché à chaque push/PR sur `main` et `develop`
- JaCoCo pour mesurer la couverture de tests (rapport sous `target/site/jacoco`)
- Spotless (Google Java Format) pour la vérification du formatage

### Principe du moindre privilège dans les workflows
- Workflow `correction.yml` : `permissions: contents: read` uniquement
- Workflow `deploy.yml` : `permissions: contents: read, packages: write` (minimum pour publier sur GHCR)

### Verrouillage des dépendances
- Toutes les versions explicitement fixées dans `pom.xml` (Mockito `5.11.0`, JUnit `5.10.2`, AssertJ `3.25.3`, Jackson `2.16.2`, etc.)
- BOM Jersey `3.1.11` importé via `dependencyManagement`

### Déploiement sécurisé
- Image Docker taguée avec le SHA du commit (`${{ github.sha }}`) pour la traçabilité
- Authentification GHCR via `${{ secrets.GITHUB_TOKEN }}` (jamais de mot de passe en clair)

### Configuration du port runtime
- `ServerConfiguration` lit `PORT` depuis l'environnement avec fallback sur `8080`, valide le format et loggue un avertissement si invalide

---
## Open Sourcing

### Questions
1. **Nommez trois avantages** de contribuer à des projets open source en tant qu’entreprise et expliquez en quoi cela peut être bénéfique pour tous.

   - **Amélioration de la réputation et attractivité des talents** : En rendant du code public et en contribuant à des projets communautaires, une entreprise démontre son expertise technique. Cela attire des développeurs compétents qui souhaitent travailler avec des équipes reconnues dans la communauté, et renforce la confiance des clients et partenaires.
   - **Réduction des coûts de maintenance** : Lorsqu’une entreprise publie un outil qu’elle utilise en interne, la communauté externe peut signaler des bugs, proposer des améliorations et soumettre des correctifs. L’entreprise bénéficie ainsi d’une force de travail distribuée qui enrichit le projet sans coût direct.
   - **Accélération de l’innovation** : Contribuer à l’open source permet d’adopter plus rapidement les meilleures pratiques du secteur, d’intégrer des technologies éprouvées par des milliers de développeurs, et de collaborer avec d’autres entreprises sur des problèmes communs — au lieu de réinventer la roue en interne.

2. **Décrivez trois défis** liés à la mise en place d’un projet open source et justifiez votre réponse.

   - **Gouvernance et gestion des contributions** : Ouvrir un projet au public implique de définir des processus clairs pour accepter ou refuser des contributions, gérer les conflits d’opinion sur l’orientation du projet, et maintenir une cohérence architecturale malgré des contributeurs aux styles variés. Sans gouvernance solide, le projet peut se fragmenter ou perdre en qualité.
   - **Sécurité et confidentialité** : Rendre le code public expose potentiellement des vulnérabilités à des acteurs malveillants avant qu’elles ne soient corrigées. Il faut aussi s’assurer qu’aucune donnée sensible (clés API, credentials, logique métier propriétaire) ne se retrouve accidentellement dans le dépôt public.
   - **Charge de maintenance à long terme** : Un projet open source populaire génère des issues, des pull requests et des demandes de support en continu. Sans ressources dédiées pour maintenir le projet, la dette technique s’accumule, les contributeurs se découragent, et le projet peut tomber en abandon — ce qui nuit autant aux utilisateurs externes qu’à l’entreprise elle-même.

3. Nommez une entreprise qui contribue activement à l’open source et expliquez comment cette stratégie lui est bénéfique.

   **Microsoft** est un exemple emblématique : l’entreprise contribue massivement à l’open source avec des projets comme VS Code, TypeScript, .NET Core, et est l’un des plus grands contributeurs sur GitHub. Cette stratégie lui est bénéfique car elle a transformé son image auprès des développeurs — autrefois perçue comme hostile à l’open source — en une entreprise de référence dans l’écosystème. VS Code, par exemple, est devenu l'éditeur le plus utilisé au monde, ce qui ancre des millions de développeurs dans l’écosystème Microsoft (Azure, GitHub Copilot, etc.).

 
## Contribution externe :
### CODE_OF_CONDUCT :
1. Si vous utilisez un modèle pour ‘CODE_OF_CONDUCT.md’,vous devez **citer sa source** et **expliquer pourquoi** vous l’avez choisi dans le fichier :

   Notre `CODE_OF_CONDUCT.md` est adapté du **[Contributor Covenant](https://www.contributor-covenant.org), version 2.1**, tel qu’indiqué dans la section Attribution du fichier. Nous avons choisi ce modèle car il est la référence standard adoptée par la grande majorité des projets open source (GitHub, Linux Foundation, Mozilla, etc.), ce qui le rend immédiatement reconnaissable et légitime. Sa structure claire — standards, responsabilités, procédures d’application graduées — couvre tous les cas nécessaires sans surcharge inutile. De plus, sa licence Creative Commons Attribution 4.0 autorise explicitement son adaptation, ce qui nous permet de l’utiliser sans problème de plagiat à condition de citer la source, ce que nous faisons.

### LICENCE :
1. Indiquez les **trois raisons principales** ayant motivé votre choix par rapport aux autres licences :

   Nous avons choisi la licence **MIT** pour les trois raisons suivantes :
   - **Permissivité maximale** : La licence MIT impose très peu de contraintes. N’importe qui peut utiliser, modifier, distribuer ou intégrer notre code dans un projet commercial, à condition de conserver l’avis de copyright. Contrairement à la GPL, elle n’oblige pas les projets dérivés à être eux-mêmes open source, ce qui élargit le bassin de contributeurs et d’utilisateurs potentiels.
   - **Simplicité et lisibilité** : Le texte de la licence MIT est court, clair et compris par tous les développeurs. Cela évite toute ambiguïté juridique et facilite l’adoption du projet par d’autres équipes ou entreprises qui n’ont pas à consulter un juriste pour valider l’utilisation.
   - **Standard académique et industriel** : La MIT est l’une des licences les plus utilisées dans les projets universitaires et industriels. Dans le cadre d’un projet académique comme celui-ci, elle est cohérente avec les pratiques du milieu, et elle est explicitement reconnue et approuvée par l’Open Source Initiative (OSI).

### CONTRIBUTING :
1. Si vous utilisez un modèle, vous devez **citer sa source** et **expliquer pourquoi** vous l’avez choisi dans le fichier

   Notre `CONTRIBUTING.md` s’inspire du **[Nayafia Contributing Template](https://github.com/nayafia/contributing-template/blob/HEAD/CONTRIBUTING-template.md)**, tel qu’indiqué dans la section « Why We Chose This Model » du fichier. Nous avons retenu ce modèle pour sa structure complète et éprouvée qui couvre tous les aspects essentiels d’une contribution (processus, conventions de branches, revue de code, rapport de bugs, etc.). Il a été entièrement réécrit et adapté aux outils concrets de notre projet (Java 21, Maven, Spotless, MongoDB, GitHub Actions) pour éviter tout plagiat tout en bénéficiant d’une base solide.

## Description des stories ajoutées

### Ajouter un produit aux favoris

Permet à un acheteur de gérer sa liste de produits favoris et de la consulter. L'acheteur est identifié via le header `X-Buyer-Username`, cohérent avec l'identification utilisée pour les offres.

## Critères de succès

- Un acheteur peut ajouter un produit à ses favoris
- Un acheteur peut retirer un produit de ses favoris
- Un acheteur peut consulter la liste complète de ses produits favoris
- Ajouter un produit déjà en favoris retourne une erreur `409`
- Retirer un produit absent des favoris retourne une erreur `404`
- Retourne `404` si le produit n'existe pas

## Spécifications

### Route 1 — Ajouter aux favoris

**Path**

    POST /products/{productId}/favorites

**Headers**

| Header | Requis | Description |
|--------|--------|-------------|
| `X-Buyer-Username` | Oui | Nom d'utilisateur de l'acheteur |

**Réponses**

`201 Created` — produit ajouté aux favoris *(aucun corps)*

`404 Not Found` — produit introuvable

    { "error": "NOT_FOUND", "description": "..." }

`409 Conflict` — produit déjà dans les favoris

    { "error": "ALREADY_EXISTS", "description": "..." }

---

### Route 2 — Retirer des favoris

**Path**

    DELETE /products/{productId}/favorites

**Headers**

| Header | Requis | Description |
|--------|--------|-------------|
| `X-Buyer-Username` | Oui | Nom d'utilisateur de l'acheteur |

**Réponses**

`204 No Content` — produit retiré des favoris *(aucun corps)*

`404 Not Found` — produit introuvable ou absent des favoris

    { "error": "NOT_FOUND", "description": "..." }

---

### Route 3 — Consulter les favoris

**Path**

    GET /buyers/{username}/favorites

**Headers**

*(aucun header requis)*

**Réponses**

`200 OK`

    {
      "products": [
        {
          "id": "abc123",
          "createdAt": "2026-04-12T10:00:00Z",
          "title": "Laptop gaming",
          "description": "Très bon état...",
          "suggestedPrice": 850.00,
          "category": "electronics",
          "saleStatus": "ongoing",
          "seller": {
            "id": "seller-xyz",
            "name": "Jean Tremblay"
          },
          "offers": {
            "count": 3,
            "avgAmount": 900.00
          }
        }
      ]
    }

| Champ | Type | Description |
|-------|------|-------------|
| `products` | `array` | Liste des produits en favoris (vide si aucun) |
| `products[].saleStatus` | `string` | `ongoing` ou `sold` |
| `products[].offers.count` | `number` | Nombre d'offres reçues |
| `products[].offers.avgAmount` | `number` | Montant moyen des offres (`null` si aucune offre) |


---

### Historique des offres reçues par produit

Permet au vendeur de consulter toutes les offres soumises sur l'un de ses produits, avec leur statut (en attente ou gagnante). Cela donne de la visibilité au vendeur sur l'intérêt porté à ses produits.

## Critères de succès

- La route retourne la liste complète des offres pour un produit donné
- Seul le vendeur propriétaire du produit peut consulter cet historique
- Chaque offre indique si elle est en attente (`pending`) ou gagnante (`winner`)
- Retourne `404` si le produit n'existe pas
- Retourne `403` si le vendeur n'est pas propriétaire du produit

## Spécifications

### Requête

**Path**

    GET /products/{productId}/offers/history

**Headers**

| Header | Requis | Description |
|--------|--------|-------------|
| `X-Seller-Id` | Oui | Identifiant du vendeur — doit correspondre au vendeur du produit |

### Réponses

**200 OK**

    {
      "productId": "abc123",
      "offers": [
        {
          "buyer": "johndoe",
          "amount": 120.00,
          "message": "Je suis très intéressé par ce produit...",
          "createdAt": "2026-04-12T10:00:00Z",
          "status": "pending"
        },
        {
          "buyer": "janedoe",
          "amount": 135.00,
          "message": "Je peux venir chercher le produit dès aujourd'hui...",
          "createdAt": "2026-04-12T11:00:00Z",
          "status": "winner"
        }
      ]
    }

| Champ | Type | Description |
|-------|------|-------------|
| `productId` | `string` | Identifiant du produit |
| `offers[].buyer` | `string` | Nom d'utilisateur de l'acheteur |
| `offers[].amount` | `number` | Montant de l'offre |
| `offers[].message` | `string` | Message accompagnant l'offre |
| `offers[].createdAt` | `string` | Date de soumission de l'offre (ISO 8601) |
| `offers[].status` | `string` | `pending` ou `winner` |

**404 Not Found** — produit introuvable

    { "error": "NOT_FOUND", "description": "Product with id abc123 does not exist" }

**403 Forbidden** — vendeur non propriétaire du produit

    { "error": "NOT_PERMITTED", "description": "Seller with id xyz does not own product with id abc123" }

---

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
