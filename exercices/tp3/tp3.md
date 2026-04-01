# TP3

# Exercices - TP3

# Planification du travail :

## Github Project: Tableau Kanban

![Github Project](./images/tp3-project.png)

## Milestone

![Milestone TP3](./images/tp3-milestones-1.png)
![Milestone TP3](./images/tp3-milestones-2.png)

## Issues (3 minimum)

### Issue 1: Ajouter la persistance MongoDB avec Morphia #55

![Issue 1](./images/tp3-issue-1.png)

### Issue 2: Mettre en place le déploiement continu avec Docker et GitHub Actions #50

![Issue 2](././images/tp3-issue-2.png)

### Issue 3: Implémenter la vente d’un produit à partir d’une offre #49

![Issue 3](./images/tp3-issue-3.png)

## Pull Requests (3 minimum)

### PR 1: feat: add MongoDB persistence with Morphia #61

![PR 1 - Overview](./images/tp3-pr-1-final.png)

### PR 2: feat: add TP3 CD - Dockerfile, PORT env, GitHub Actions deploy, docke… #59

![PR 2 - Overview](./images/tp3-pr-2-final.png)

### PR 3: feat: Implémentation - POST /products/{productId}/sell #57

![PR 3 - Overview](./images/tp3-pr-3-1.png)
![PR 3 - Overview](./images/tp3-pr-3-2.png)
![PR 3 - Overview](./images/tp3-pr-3-3.png)

## Arbre de commits

**Convention utilisée** :\
`feat:`, `fix:`, `docs:`, `style:`, `refactor:`
![Arbre de commits](./images/tp3-commit-tree-1.png)
![Arbre de commits](./images/tp3-commit-tree-2.png)
![Arbre de commits](./images/tp3-commit-tree-3.png)
![Arbre de commits](./images/tp3-commit-tree-4.png)
![Arbre de commits](./images/tp3-commit-tree-5.png)

## Rétrospective - Intégration continue et tests

### Pipeline CI

**Avant l'implémentation du pipeline CI :**
Avant l'implémentation du pipeline de tests automatisés, combien de temps passiez-vous à vérifier et tester manuellement le code lors des intégrations et des remises ?

| Phase               | Temps moyen | Fréquence     |
| ------------------- | ----------- | ------------- |
| Vérification locale | 25 min      | Par feature   |
| Recette complète    | 1h30        | Par livraison |

**Après l'implémentation du CI :**\
Après l'implémentation du CI, combien de temps passiez-vous à faire ces vérifications?

| <br />                 | Avant                | Après             | Amélioration               |
| ---------------------- | -------------------- | ----------------- | -------------------------- |
| Temps tests manuels    | \~2h                 | \~20 min          | -83%                       |
| Couverture tests       | 45%                  | 78%               | +33%                       |
| Détection moyenne bugs | 2-3 bugs / livraison | 1 bug / livraison | Amélioration significative |

**Points positifs apportés par le CI (3 minimum) :**
Quels sont les points positifs que le CI a apportés à votre processus? Donnez-en au moins 3.

1. **Détection rapide des erreurs :** Les bugs sont identifiés immédiatement après un commit ou une pull request, ce qui évite leur propagation.

2. **Gain de temps important :** Réduction significative des tests manuels, permettant de se concentrer davantage sur le développement.

3. **Amélioration de la qualité du code :** Grâce aux tests automatisés et aux vérifications de formatage, le code est plus propre et plus stable.

**Risque potentiel introduit par le CI :**  L’intégration continue introduit certains risques, notamment une fausse impression de sécurité si les tests automatisés ne couvrent pas suffisamment de cas, ce qui peut laisser passer des bugs malgré un pipeline réussi. Elle crée aussi une dépendance au pipeline, où une panne ou une mauvaise configuration peut ralentir ou bloquer toute l’équipe. De plus, la mise en place initiale du CI peut être complexe et demander un investissement en temps non négligeable. Enfin, l’utilisation de services comme GitHub Actions implique une consommation limitée de ressources, et un pipeline mal optimisé peut entraîner un dépassement des minutes allouées.

## Tests

**Proportion temps code vs tests et Évolution de cette proportion :**\
Quelle proportion de temps passez-vous à faire l'implémentation du code fonctionnel par rapport à celui des tests? Est-ce que cette proportion évolue au fil du temps? Pourquoi?
Initialement, nous consacrions environ **80 % du temps à l’implémentation du code fonctionnel** contre **20 % aux tests**. Cette répartition s’explique par la priorité donnée à la mise en place rapide des fonctionnalités principales.

Au fil du projet, cette proportion a évolué vers un ratio plus équilibré d’environ **55 % pour le code et 45 % pour les tests**. Plusieurs facteurs expliquent cette évolution :

* **Maturité progressive des tests** : la mise en place d’outils et de structures réutilisables (helpers, fixtures) a réduit le coût d’écriture des tests.

* **Détection précoce des erreurs** : les tests automatisés permettent d’identifier rapidement les défauts, diminuant le temps consacré au débogage tardif.

* **Intégration des bonnes pratiques** : l’adoption de pratiques inspirées du TDD et de l’intégration continue a renforcé l’importance accordée aux tests dans le cycle de développement.

**Impact sur le processus :**\
L'implémentation de tests augmente naturellement la charge de travail. Comment cela a-t-il affecté votre processus? (ex : taille des issues/PRs, temps d'implémentation, planification, etc.)
L’intégration systématique des tests a entraîné une transformation notable de notre processus de développement :

* **Augmentation de la charge initiale** : le temps d’implémentation a augmenté d’environ 20 à 25 %, en raison de l’écriture des tests associés.

* **Réduction du temps de débogage** : cette charge a été compensée par une diminution significative du temps consacré à la correction des erreurs.

* **Pull requests plus petites mais plus fréquentes** : afin de faciliter la validation, les PRs ont été découpées en unités plus granulaires.

* **Planification plus rigoureuse** : les tâches incluent désormais explicitement l’effort lié aux tests, avec une meilleure estimation du travail.

Cependant, un facteur organisationnel important a influencé notre processus : **la validation des tests reposait principalement sur une seule personne**. Cette centralisation a alourdi la charge de travail, ralenti certaines validations et mis en évidence une dépendance critique dans le workflow de l’équipe.

Malgré cela, l’introduction des tests a permis une réduction notable des défauts et une amélioration globale de la qualité du produit.

**Confiance dans le code :**\
Avez-vous plus confiance en votre code maintenant que vous avez des tests? Justifiez.
La mise en place de tests automatisés a considérablement renforcé la confiance envers le code produit. Ceux-ci permettent de valider de manière systématique le respect des comportements attendus, incluant les cas normaux, les cas limites ainsi que les conditions d’erreur.
Cette confiance est toutefois nuancée par le fait que la validation des tests étant concentrée entre les mains d’un nombre restreint de personnes, une dépendance s’est créée. Malgré cela, la présence de tests automatisés demeure un facteur déterminant dans l’amélioration globale de la qualité logicielle et dans la réduction des risques de régression.

**Améliorations possibles (3 minimum) :**
Que pouvez-vous faire pour améliorer l'état de vos tests? Donnez au moins 3 solutions.

1. **Mieux répartir la responsabilité des tests dans l’équipe**\
   Encourager tous les membres à participer à l’écriture et à la validation des tests afin de réduire la dépendance et améliorer la fluidité du processus.

2. **Augmenter la couverture des tests d’intégration**\
   Développer davantage de scénarios end-to-end couvrant les flux critiques du système, afin de compléter les tests unitaires.

3. **Mettre en place un suivi régulier de la couverture de tests**\
   Analyser périodiquement les rapports de couverture pour identifier les zones sous-testées et prioriser leur amélioration.

4. **Aligner les tests avec l’évolution des fonctionnalités**\
   Adapter continuellement les tests aux nouvelles user stories afin de garantir leur pertinence et leur efficacité à long terme.

## Diagrammes d'architecture

### Décrire les rôles de classes principales:

### Diagramme révisé (TP3):

![Diagramme d’architecture TP3](./images/tp3-diagClass.png)

**Outils utilisés :**

### Choix d'architecture :

### Description des rôles des classes principales
### Couche API
#### HealthResource
**Rôle :** Vérifier l’état de santé du service.

**Responsabilités :**

- **reçoit** GET /health.
- **retourne** un `HealthResponse` indiquant l’état du système.
### SellerResource
- **Rôle** : Ressource REST pour la gestion des vendeurs.

- **Responsabilités** :

- **reçoit** POST /sellers (`CreateSellerRequest`) et GET /sellers/{sellerId}.
- **utilise** `SellerAssembler` pour convertir la requête en `SellerDto`.
- **utilise** `SellerServiceImpl` pour créer / récupérer un vendeur.
- **retourne** un `SellerResponse` (incluant les informations utiles sur les produits du vendeur).
#### ProductResource
- **Rôle** : Ressource REST pour la gestion des produits.

**Responsabilités :**

- **reçoit** POST /products (header X-Seller-Id, body `CreateProductRequest`).
- **reçoit** GET /products (filtrage) et GET /products/{productId} (détail).
- **utilise** `ProductAssembler` pour produire un `ProductDto`.
- **utilise** `ProductServiceImpl` pour créer / filtrer / obtenir les produits.
- **retourne** les réponses API liées aux produits (`ProductResponse`, `ProductsResponse`, `ProductWithDetailsResponse` selon le cas).
#### OfferResource
- **Rôle** : Ressource REST pour la création et la gestion d’offres.

**Responsabilités :**

- **reçoit** POST /products/{productId}/offers (`CreateOfferRequest`, header acheteur).
- **reçoit** les requêtes de sélection/acceptation d’offre (`AcceptOfferRequest`) selon les endpoints du projet.
- **utilise** `OfferAssembler` pour construire un OfferDto.
- **utilise** `OfferServiceImpl` pour appliquer les règles métier.
- **retourne** les réponses liées aux offres (`OfferResponse`, etc.).
#### Mappers d’exceptions
(`ProductExceptionMapper`, `SellerExceptionMapper`, `OfferExceptionMapper`, mappers de requêtes) **Rôle :** Adapter les exceptions métier au protocole HTTP.

**Responsabilités :**
- **capturent** les exceptions du domaine/application.
- **retournent** un ApiErrorResponse avec un code HTTP cohérent (400, 404, 409, 500, etc.).
### Couche Application
#### SellerServiceImpl
**Rôle :** Service métier pour la gestion des vendeurs et de leurs informations liées.

**Responsabilités :**

- **crée** les entités Seller depuis `SellerDto` (via `SellerFactory`).
- **valide** les contraintes de création.
- **utilise** `SellerRepository` pour persister / récupérer les vendeurs.
- **utilise** `ProductRepository` et `OfferRepository` pour les informations associées utiles au vendeur.
#### ProductServiceImpl
**Rôle :** Service métier pour la gestion et le filtrage des produits.

**Responsabilités :**

- **crée** les entités Product à partir de ProductDto (via `ProductFactory`).
- **valide** les règles de création (prix minimal, cohérence des données).
- **utilise** `SellerRepository` pour vérifier le vendeur.
- **utilise** `ProductRepository` pour persister / récupérer les produits.
- **utilise** `OfferRepository` pour enrichir les informations liées aux offres (ex. stats).
#### OfferServiceImpl
**Rôle :** Service métier pour la création et l’acceptation d’offres.

**Responsabilités :**

- **valide** les règles d’offre (montant minimal, contraintes de message, unicité par contexte métier, etc.).
- **utilise** ProductRepository pour retrouver le produit ciblé.
- **utilise** SellerRepository pour vérifier la cohérence métier côté vendeur.
- **utilise** OfferRepository pour persister et consulter les offres.
- **crée/manipule** les entités Offer via `OfferFactory`.
- **Assemblers** applicatifs/API
- (`SellerAssembler`, `ProductAssembler`, `OfferAssembler`) **Rôle :** Mapper entre structures API et DTOs métier.
**Responsabilités :**

- **CreateSellerRequest** -> `SellerDto`
- **CreateProductRequest** (+ sellerId) -> `ProductDto`
- **CreateOfferRequest** -> `OfferDto`
- **centraliser** le mapping et éviter de coupler les services aux objets HTTP.
### Couche Entities (Domaine)
#### Seller
**Rôle :** Représente un vendeur dans le domaine.

**Responsabilités :**

- **porte** les données métier du vendeur.
- **participe** aux relations métier avec ses produits.
#### Product
**Rôle :** Représente un produit mis en vente.

**Responsabilités :**

- **porte** les champs métier (titre, description, prix, vendeur, date, etc.).
- **a** une `ProductCategory`.
- **peut être lié** à plusieurs offres.
#### Offer
**Rôle :** Représente une offre faite sur un produit.

**Responsabilités :**

- **porte** les informations de l’offre (montant, message, acheteur, référence produit).
- **est** manipulée par `OfferServiceImpl` et utilisée pour les vues/statistiques produit.
#### ProductCategory
**Rôle :** Enumération des catégories métier de produit.

#### Factories
- (`SellerFactory`, `ProductFactory`, `OfferFactory`) **Rôle :** Encapsuler la création des entités du domaine.

**Responsabilités :**

- **centraliser** la construction des objets métier.
- **homogénéiser** l’initialisation (id, date, structure par défaut).
### Couche Infrastructure
#### Interfaces de repository
- `SellerRepository`
- `ProductRepository`
- `OfferRepository`
**Rôle :** Définir les contrats d’accès aux données, indépendamment du stockage.

#### Implémentations locales (in-memory)
- `SellerRepositoryLocal`
- `ProductRepositoryLocal`
- `OfferRepositoryLocal`
**Rôle :** Implémenter les contrats repository pour un stockage en mémoire (tests / exécution locale).

#### Implémentations Mongo (si présentes dans ton scope de diagramme)
- `SellerRepositoryMongo`
- `ProductRepositoryMongo`
- `OfferRepositoryMongo`
**Rôle :** Implémenter les mêmes contrats pour la persistance MongoDB.

#### DependencyBinder
**Rôle :** Configurer l’injection de dépendances entre interfaces et implémentations concrètes.

### Explication des choix d’architecture
**Architecture en couches**

**Le projet suit une architecture claire en 4 couches :**

- API : exposition HTTP et contrats d’échange.
- Application : orchestration des cas d’usage métier.
- Entities : cœur métier et invariants.
- Infrastructure : persistance et détails techniques.
- Ce découpage améliore :

- la lisibilité (responsabilités séparées),
- la testabilité (tests unitaires des services/domaines),
- la maintenabilité (remplacement d’implémentations repository sans toucher la logique métier).
- Dépendances et couplage
- Les services applicatifs dépendent de plusieurs repositories (`SellerRepository`, `ProductRepository`, `OfferRepository`) pour exécuter des cas d’usage transverses (seller/product/offer).
- C’est acceptable pour ce TP, mais cela peut augmenter le couplage inter-agrégats à long terme.

## Stories

***

## Story 1 – Ajouter un produit aux favoris

### Titre : Sauvegarder un produit pour le retrouver plus tard

En tant qu’acheteur, je veux pouvoir ajouter un produit à mes favoris afin de le retrouver facilement plus tard.

**Critères d'acceptation :**

-L’acheteur peut ajouter un produit à ses favoris

-L’acheteur peut retirer un produit de ses favoris

-L’acheteur peut consulter la liste de ses produits favoris

-Si un produit favori est vendu, il demeure visible dans la liste avec son état actuel

***

## Story 2 – Historique des offres reçues par produit

### Titre : Suivre l’historique des offres sur un produit

En tant que vendeur, je veux consulter l’historique des offres reçues sur un de mes produits afin d’analyser l’intérêt des acheteurs.

**Critères d’acceptation :**

-Le vendeur peut obtenir la liste des offres d’un produit lui appartenant

-Chaque offre affiche au minimum l’acheteur, le montant, la date et le message

-Les offres sont triées par date décroissante

-S’il n’y a aucune offre, une liste vide est retournée

***

## Story 3 – Recevoir une notification pour une offre

### Titre : Être averti lorsqu’un acheteur fait une offre

En tant que vendeur, je veux être averti lorsqu’un acheteur fait une offre sur un de mes produits afin de suivre l’activité sur mes annonces.

**Critères d'acceptation :**

-Lorsqu’une offre est créée, une notification est associée au vendeur du produit concerné

-Le vendeur peut consulter la liste de ses notifications

-Chaque notification affiche au minimum le produit concerné, le nom de l’acheteur et le montant proposé

-Si aucune notification n’est disponible, une liste vide est retournée

***

## Story 4 – Recherche par catégorie et plage de prix sauvegardée

### Titre : Sauvegarder un filtre de recherche

En tant qu’acheteur, je veux sauvegarder un filtre (catégorie + prix) pour le réutiliser rapidement plus tard.

**Critères d'acceptation :**

-L’acheteur peut créer un filtre sauvegardé avec catégorie et plage de prix

-L’acheteur peut lister ses filtres sauvegardés

-L’acheteur peut supprimer un filtre sauvegardé

-Si aucun filtre n’existe, une liste vide est retournée 

***

## Déclaration d'utilisation de l'IA:

**Outils d'IA utilisés :**
L’intelligence artificielle a été employée à titre d’outil d’assistance dans le but de proposer une implémentation à la fois simple et claire, ainsi que de reformuler certaines descriptions de classes et de fonctionnalités de manière plus concise. Le code ainsi suggéré a fait l’objet d’une révision, d’une adaptation et d’une validation rigoureuses par l’équipe, afin d’en assurer la conformité aux exigences du travail pratique, à l’architecture du projet ainsi qu’aux bonnes pratiques de développement logiciel.
