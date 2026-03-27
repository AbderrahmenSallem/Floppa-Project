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

![PR 1 - Overview](./images/tp3-pr-1-1.png)
![PR 1 - Overview](./images/tp3-pr-1-2.png)
![PR 1 - Overview](./images/tp3-pr-1-3.png)

### PR 2: feat: implement selected offer in seller details (GET /sellers/{sellerId}) with tests #60

![PR 2 - Overview](./images/tp3-pr-2-1.png)
![PR 2 - Overview](./images/tp3-pr-2-2.png)
![PR 2 - Overview](./images/tp3-pr-2-3.png)

### PR 3: feat: Implémentation - POST /products/{productId}/sell #57

![PR 3 - Overview](./images/tp3-pr-3-1.png)
![PR 3 - Overview](./images/tp3-pr-3-2.png)
![PR 3 - Overview](./images/tp3-pr-3-3.png)

## Arbre de commits

**Convention utilisée** :\
`feat:`, `fix:`, `docs:`, `style:`, `refactor:`
![Arbre de commits](./images/tp3-commit-tree.png)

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

![Diagramme d’architecture TP3](./images/tp3-commit-tree-1.png)
![Diagramme d’architecture TP3](./images/tp3-commit-tree-2.png)
![Diagramme d’architecture TP3](./images/tp3-commit-tree-3.png)
![Diagramme d’architecture TP3](./images/tp3-commit-tree-4.png)
![Diagramme d’architecture TP3](./images/tp3-commit-tree-5.png)

**Outils utilisés :**

### Choix d'architecture :

### Décscription des rôles de classes principales:

#### :

**Rôle:**

**Responsabilités principales :**

#### :

**Rôle:**

##### :

**Responsabilités principales :**

#### :

#### :

**Rôles :**

**Responsabilités principales :**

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

## Story 2 – Consulter ses ventes

### Titre : Voir les produits que j’ai vendus

En tant que vendeur, je veux consulter la liste de mes produits vendus afin de garder un aperçu de mes ventes.

**Critères d’acceptation :**

-Le vendeur peut consulter la liste de ses produits vendus

-Chaque produit de la liste affiche au minimum son titre, le nom de l’acheteur retenu et le montant final

-Si aucun produit n’a été vendu, une liste vide est retournée

-Les produits non vendus n’apparaissent pas dans cette liste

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

## Story 4 – Rechercher un produit

### Titre : Chercher un produit avec des mots-clés

En tant qu’acheteur, je veux rechercher un produit avec des mots-clés afin de trouver plus rapidement ce qui
m’intéresse.

**Critères d'acceptation :**

-L’acheteur peut saisir un ou plusieurs mots-clés pour effectuer une recherche

-La recherche prend en compte au minimum le titre et la description du produit

-Seuls les produits correspondant aux mots-clés saisis sont retournés

-Si aucun produit ne correspond à la recherche, une liste vide est retournée

***

## Déclaration d'utilisation de l'IA:

**Outils d'IA utilisés :**
L’intelligence artificielle a été employée à titre d’outil d’assistance dans le but de proposer une implémentation à la fois simple et claire, ainsi que de reformuler certaines descriptions de classes et de fonctionnalités de manière plus concise. Le code ainsi suggéré a fait l’objet d’une révision, d’une adaptation et d’une validation rigoureuses par l’équipe, afin d’en assurer la conformité aux exigences du travail pratique, à l’architecture du projet ainsi qu’aux bonnes pratiques de développement logiciel.
