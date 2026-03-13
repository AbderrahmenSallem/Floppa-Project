# TP2
# Exercices - TP2


## Github Project : Tableau Kanban 
![GitHub_Project](./images/tp2-project.png) 

## Milestone
Détails du milestone du TP1 incluant les issues associées et la date de fin

 ![Milestone](./images/tp2-milestone-1.png) 
  ![Milestone](./images/tp2-milestone-2.png) 

## Issues (3 exemples) :

 ### Issue #26 - Docs — Rétrospective sur le processus :
   ![Issue_1](./images/tp2-issue-1.png) 
 
 ### Issue #25 - Chore — Mise en place de l’intégration continue (CI):

   ![Issue_2](./images/tp2-issue-2.png) 
 
 ### Issue #45 - Chore — Corrections suite au feedback du TP1 :
   ![Issue_3](./images/tp2-issue-3.png)

## Pull Requests (3 exemples) :

### PR 1#feat: implement seller v2 (GET /sellers/{sellerId}) with offer stats and tests #44 : 
![PR 1](./images/tp-2-pullrequest-1.png)

![PR 1](./images/tp-2-pullrequest-2.png)

![PR 1](./images/tp-2-pullrequest-3.png.png)


### PR 2 feat: implement GET /products/{productId} endpoint #42:

 :
![PR 2](./images/tp-2-pullrequest-1.png)

![PR 2](./images/tp2-pullrequest.2.1.png)

### PR : feat: implement offer creation (POST /products/{productId}/offers) with validations and tests #35

![PR 3](./images/tp2-pullrequest-3.png)

![PR 3](./images/tp2-pullrequest-3.2.png)


## Arbre de commits

**Screenshots**  
Aperçu de l'arbre des commits : 

![Commit](./images/tp2-arbre-commit-1.png)

![Commit](./images/tp2-arbre-commit-2.png)

![Commit](./images/tp2-arbre-commit-3.png)

# Rétrospective sur le processus

## Métriques mesurées

| Métrique | Moyenne | Minimum | Maximum |
|---|---:|---:|---:|
| Temps d’implémentation d’une issue | 4 h | 3 h | 5 h |
| Temps d’intégration d’une PR | 1 h | 10 min | 6 h |
| Nombre de personnes par issue | 1 personne | 2 personne | 2 personne |
| Nombre de relecteurs par PR | 2 personne | 1 personne | 3 personne |
| Issues en cours simultanément | 4 issues | 4 issues | 5 issues |
| PRs en relecture simultanément | 1 pull-request | 0 pull-request | 2 pull-request |


> Note : Les temps sont basés sur la durée écoulée de PR actuellement ouvertes (opened → maintenant). Les métriques “simultanément” proviennent du board filtré par assigné.
---

### Analyse et réflexions
**Selon vous, est-ce que les issues/pull-requests prenaient trop de temps à être terminer? Ou pas assez? Quel serait le temps idéal (approximatif) pour chacun ?**
Selon nos métriques, le temps moyen d’implémentation d’une issue est de 4 heures (entre 3h et 5h), et le temps moyen d’intégration d’une PR est de 1 heure (entre 10 minutes et 6 heures). Ces durées sont globalement raisonnables pour un TP universitaire : les issues sont suffisamment découpées pour être complétées dans une demi-journée de travail, ce qui favorise un rythme soutenu sans être fragmenté excessivement.
Cependant, les PR pouvant aller jusqu’à 6 heures suggèrent que certaines étaient probablement trop volumineuses, ce qui peut ralentir la revue et augmenter le risque d’erreurs.
Un temps idéal approximatif serait :
Issue : 3 à 4 heures maximum, pour conserver un bon niveau de granularité.
PR : 30 à 90 minutes, afin de maintenir un cycle d’intégration fluide et des revues efficaces.

**Quel est le lien entre la taille de ces issues/pull-requests et le temps que ça prenait à les terminer?**
La taille des issues et des PRs est directement corrélée au temps nécessaire pour les finaliser. Nos issues, d’une durée moyenne de 4 heures, reflètent des tâches de taille intermédiaire : ni trop petites (ce qui créerait une surcharge de coordination), ni trop larges (ce qui bloquerait l’avancement).
Pour les PRs, la moyenne d’1 heure indique un bon équilibre entre rapidité d’intégration et qualité de revue. Les PR très rapides (10 minutes) correspondent probablement à de petites corrections ou ajustements, tandis que les PR atteignant 6 heures révèlent des changements plus importants, possiblement trop volumineux pour une revue optimale.
Ainsi, plus une issue ou une PR est large en portée (nombre de fichiers modifiés, complexité fonctionnelle), plus le temps de complétion et de validation augmente. Maintenir des tâches de taille modérée permet de conserver un flux de travail stable, une meilleure lisibilité du code et une intégration continue plus efficace.

**Donnez au moins 3 trucs pour améliorer votre processus (tailles des issues/pr, communication, code-reviews, uniformisation, etc)**

1/ Découper les issues et limiter la taille des PR (ex. 1 endpoint = 1 PR, PR plus petites) pour accélérer la relecture et l’intégration.  
2/ Assigner un relecteur dès l’ouverture et viser une première review en < 12–24 h (reviews obligatoires).  
3/ Limiter le WIP : réduire le nombre d’issues “In progress” en parallèle afin d’éviter les PR qui stagnent et accélérer la finition.

## Architecture 
### Diagramme :
Notre diagramme d'architecture simplifié :
![Architecture](./images/tp2-diagramme.png)
### Décscription des rôles de classes principales:

### Couche API

#### SellerResource

**Rôle :** Ressource REST pour la gestion des vendeurs.  
**Responsabilités :**
- **reçoit** les requêtes `POST /sellers` (`CreateSellerRequest`) et `GET /sellers/{sellerId}`.
- **utilise** `SellerAssembler` pour convertir la requête en `SellerDto`.
- **utilise** `SellerService` pour créer / trouver un vendeur et récupérer ses produits.
- **retourne** un `SellerResponse` (et une liste de `ProductResponse` pour les produits du vendeur).

#### ProductResource

**Rôle :** Ressource REST pour la gestion des produits.  
**Responsabilités :**
- **reçoit** `POST /products` (header `X-Seller-Id`, body `CreateProductRequest`).
- **reçoit** `GET /products` (filtre) et `GET /products/{productId}` (détails d’un produit).
- **utilise** `ProductAssembler` pour construire un `ProductDto`.
- **utilise** `ProductService` pour créer un produit et filtrer / obtenir les produits.
- **retourne** un `ProductsResponse` (liste filtrée) ou un `ProductWithDetailsResponse` (détail d’un produit).

#### OfferResource

**Rôle :** Ressource REST pour la création d’offres sur un produit.  
**Responsabilités :**
- **reçoit** `POST /products/{productId}/offers` (`CreateOfferRequest`, header `X-Buyer-Username`).
- **utilise** `OfferAssembler` pour construire un `OfferDto`.
- **utilise** `OfferService` pour appliquer les règles métier (montant minimal, message ≥ 50 caractères, 1 offre par acheteur).
- **retourne** un `OfferResponse` ou des erreurs via les exception mappers.

#### Exception mappers (`ProductExceptionMapper`, `SellerExceptionMapper`, `OfferExceptionMapper`, mappers de requêtes)

**Rôle :** Adapter les exceptions métier au protocole HTTP.  
**Responsabilités :**
- **utilisent** les exceptions (`ProductNotFoundException`, `InvalidProductPriceException`, etc.).
- **retournent** un `ApiErrorResponse` avec les bons codes HTTP (400, 404, 409, 500).

---

### Couche Application

#### SellerService

**Rôle :** Service métier pour la gestion des vendeurs et de leurs produits.  
**Responsabilités :**
- **crée** les entités `Seller` à partir de `SellerDto` (via `SellerFactory`).
- **valide** l’âge minimal (18 ans) et les champs obligatoires.
- **utilise** `ISellerRepository` pour **sauvegarder** et **trouver** les vendeurs.
- **utilise** `IProductRepository` pour **trouver** les produits liés à un vendeur (`getProducts(sellerId)`).

#### ProductService

**Rôle :** Service métier pour la gestion et le filtrage des produits.  
**Responsabilités :**
- **crée** les entités `Product` à partir de `ProductDto` (via `ProductAssembler` + `ProductFactory`).
- **valide** le prix minimal (≥ 1).
- **utilise** `ISellerRepository` pour **s’assurer** que le vendeur existe avant la création.
- **utilise** `IProductRepository` pour **sauvegarder** (`createProduct`) et **trouver** les produits (`getProducts`, `getProduct`).
- **calcule** les statistiques d’offres (nombre, moyenne) en **utilisant** `IOfferRepository` et retourne ces infos dans `ProductSummaryDto` (puis `ProductWithDetailsResponse`).

#### OfferService

**Rôle :** Service métier pour la création d’offres.  
**Responsabilités :**
- **valide** le message (longueur minimale) et le montant minimal (≥ prix suggéré du produit).
- **utilise** `IProductRepository` pour **trouver** le produit associé.
- **utilise** `IOfferRepository` pour vérifier s’il existe déjà une offre d’un même acheteur sur le produit et pour **sauvegarder** la nouvelle offre.
- **crée** les entités `Offer` (via `OfferFactory`) à partir d’un `OfferDto`.

#### Assemblers (`SellerAssembler`, `ProductAssembler`, `OfferAssembler`)

**Rôle :** Mapper entre format API (requests) et DTOs d’application.  
**Responsabilités :**
- **se transforment en** (`maps to`) : `CreateSellerRequest` → `SellerDto`, `CreateProductRequest` + sellerId → `ProductDto`, `CreateOfferRequest` → `OfferDto`.
- Centraliser le mapping pour que les Services ne dépendent pas directement des classes de requêtes.

---

### Couche Entities (Domaine)

#### Seller

**Rôle :** Représente un vendeur dans le domaine.  
**Responsabilités :**
- Contient les informations de base (nom, date de naissance, email, téléphone, bio, dates de création).
- Sert de racine pour les produits d’un vendeur (relation **has products** dans le diagramme).

#### Product

**Rôle :** Représente un produit en vente.  
**Responsabilités :**
- Contient les champs métier (titre, description, prix, catégorie, vendeur, date de création).
- **a** une `ProductCategory`.

#### Offer

**Rôle :** Représente une offre faite par un acheteur sur un produit.  
**Responsabilités :**
- Contient le montant, le message, l’acheteur et le produit ciblé.
- Utilisée par `OfferService` et `ProductService` (statistiques d’offres).

#### Factories (`SellerFactory`, `ProductFactory`, `OfferFactory`)

**Rôle :** Centraliser la création des entités.  
**Responsabilités :**
- **créent** des entités en générant les identifiants (`IdGenerator`) et les dates de création.
- **masquent** les détails de construction aux services.

---

### Couche Infrastructure

#### ISellerRepository / SellerRepositoryLocal

**Rôle :** Accès aux vendeurs (stockage en mémoire).  
**Responsabilités :**
- **implémente** l’interface de repository des vendeurs.
- **sauvegarde** (`createSeller`) et **trouve** (`getSellerById`, `sellerExists`) les vendeurs dans une `Map`.

#### IProductRepository / ProductRepositoryLocal

**Rôle :** Accès aux produits (stockage en mémoire).  
**Responsabilités :**
- **implémente** l’interface de repository des produits.
- **sauvegarde** les produits (`createProduct`).
- **trouve** les produits par vendeur (`getProducts(sellerId)`) ou tous les produits (`getProducts()`).
- **trouve** un produit par id (`getProduct(id)`).

#### IOfferRepository / OfferRepositoryLocal

**Rôle :** Accès aux offres (stockage en mémoire).  
**Responsabilités :**
- **implémente** l’interface de repository des offres.
- **sauvegarde** les offres (`createOffer`).
- **vérifie** l’existence d’une offre pour un acheteur / produit.
- **trouve** les offres d’un produit (`getOffersByProductId`).

---

## Explication des choix d’architecture

### Architecture en couches (verticale)

L’architecture est organisée en 4 couches :

- **API** : ressources REST, requests et responses (contrat HTTP).
- **Application** : services, assemblers et DTOs (logique métier et orchestration).
- **Entities** : modèle de domaine (`Seller`, `Product`, `Offer`, `ProductCategory`, factories).
- **Infrastructure** : implémentations des repositories en mémoire et binder de dépendances.

Les Resources **reçoivent** des requêtes HTTP, délèguent la logique aux Services de la couche Application, qui **utilisent** les Repositories pour **trouver / sauvegarder** les entités du domaine.

### Relations suspectes et pistes de correction

1. **Dépendances croisées Services ↔ Repositories de plusieurs agrégats**

   - `SellerService` dépend de `IProductRepository` pour retourner les produits d’un vendeur.  
   - `ProductService` dépend de `ISellerRepository` pour vérifier l’existence du vendeur.  
   - `OfferService` dépend à la fois de `IProductRepository` et `IOfferRepository`.

   **Risque :** agrégats fortement couplés, difficile à séparer (ex. microservices par domaine).  
   **Piste :** introduire, à moyen terme, des services plus spécifiques (par exemple un service “Catalogue” qui orchestre produits + offres) ou des ports plus fins pour limiter ces dépendances.

2. **Règles métier codées en dur dans les Services**

   - Prix minimal du produit (1$), taille minimale des messages d’offre, âge minimal du vendeur.

   **Risque :** si les règles changent souvent, beaucoup de modifications dans les services, tests plus difficiles.  
   **Piste :** extraire ces règles dans des objets de configuration ou des validateurs dédiés injectés dans les services.

3. **Préfixe `I` sur les interfaces**

   - Les interfaces (`ISellerRepository`, `IProductRepository`, `IOfferRepository`, `ISellerService`, etc.) utilisent un préfixe de style .NET.

   **Risque :** ce n’est pas idiomatique Java (mais le prof précise que ce n’est pas pénalisé).  
   **Piste :** pour un futur TP, renommer les interfaces par rôle (`SellerRepository`, `ProductService`, etc.) et utiliser un suffixe (`Local`, `Impl`) pour les implémentations.

En résumé, l’architecture respecte bien le découpage demandé (API / Application / Domaine / Infrastructure) et le diagramme met en avant les dépendances importantes (`uses`, `receives`, `returns`, `finds / saves`, `maps to`, `implements`). Les principaux risques identifiés concernent surtout le couplage entre services et repositories de plusieurs agrégats et la centralisation des règles métier dans les services, qui pourront être améliorés dans un TP futur.

  
## Analyse de formatage : 
Nous utilisons le plugin Spotless pour vérifier le formatage.
Commande Maven : 
```mvn spotless:check```  et ```mvn spotless:apply``` .

## Déclaration d'utilisation de l'IA:
L’intelligence artificielle a été utilisée comme outil d’assistance pour proposer une implémentation la plus simple et claire possible, ainsi que pour reformuler certaines descriptions de classes et de fonctionnalités de manière plus concise. Le code suggéré a été relu, adapté et validé manuellement par l’équipe afin de s’assurer qu’il respecte les exigences du TP, l’architecture du projet et les bonnes pratiques de développement.




