# TP3
# Exercices - TP3

# Planification du travail :


## Github Project

![Github Project](../images/.png))

## Milestone

![Milestone TP3](../images/.png) 

## Issues (3 minimum)

### Issue 1: 

![Issue 1](../images/.png)

### Issue 2: 

![Issue 2](../../images/.png)

### Issue 3:

![Issue 3](../images/.png)

## Pull Requests (3 minimum)

### PR 1 + review: 

![PR 1 - Overview](../images/.png)

### PR 2: 

![PR 2 - Overview](../images/.png)

### PR 3: 

![PR 3 - Overview](../images/.png)

## Arbre de commits

**Convention utilisée** :  
`feat:`, `fix:`, `docs:`, `style:`, `refactor:`
![Arbre de commits](../images/.png)

## Rétrospective - Intégration continue et tests

### Pipeline CI

**Avant l'implémentation du pipeline CI :**
Avant l'implémentation du pipeline de tests automatisés, combien de temps passiez-vous à vérifier et tester manuellement le code lors des intégrations et des remises ?
| Phase               | Temps moyen | Fréquence       |
|---------------------|-------------|-----------------|
| Vérification locale |         | Par feature      |
| Recette complète    |         | Par livraison   |

**Après l'implémentation du CI :**  
Après l'implémentation du CI, combien de temps passiez-vous à faire ces vérifications?  
|                         | Avant  | Après   | Amélioration |
|-------------------------|--------|---------|--------------|
| Temps tests manuels     |    |      |        |
| Couverture tests        |    |    |      |
| Détection moyenne bugs  |    |       |         |

**Points positifs apportés par le CI (3 minimum) :**
Quels sont les points positifs que le CI a apportés à votre processus? Donnez-en au moins 3.
1. ** **  
   
2. ** **  
   
3. ** **  
   
**Risque potentiel introduit par le CI :**  

### Tests

**Proportion temps code vs tests et Évolution de cette proportion :**  
Quelle proportion de temps passez-vous à faire l'implémentation du code fonctionnel par rapport à celui des tests? Est-ce que cette proportion évolue au fil du temps? Pourquoi?

**Impact sur le processus :**  
L'implémentation de tests augmente naturellement la charge de travail. Comment cela a-t-il affecté votre processus? (ex : taille des issues/PRs, temps d'implémentation, planification, etc.)

**Confiance dans le code :**  
Avez-vous plus confiance en votre code maintenant que vous avez des tests? Justifiez.

**Améliorations possibles (3 minimum) :**
Que pouvez-vous faire pour améliorer l'état de vos tests? Donnez au moins 3 solutions.
1. 
2.
3. 
## Diagrammes d'architecture

### Décrire les rôles de classes principales:

### Diagramme révisé (TP3):
![Diagramme d’architecture TP3](../images/.png)

**Outils utilisés :**

### Choix d'architecture :
### Décscription des rôles de classes principales:
####  :
 **Rôle:** 

 **Responsabilités principales :** 
    
####  :
  **Rôle:** 
  
##### :

  **Responsabilités principales :** 
  
#### :

#### :
  **Rôles :**
  
  
  **Responsabilités principales :**
  

## Stories

---

## Story 1 – Ajouter un produit aux favoris
### Titre : Sauvegarder un produit pour le retrouver plus tard

En tant qu’acheteur, je veux pouvoir ajouter un produit à mes favoris afin de le retrouver facilement plus tard.

**Critères d'acceptation :**

-L’acheteur peut ajouter un produit à ses favoris

-L’acheteur peut retirer un produit de ses favoris

-L’acheteur peut consulter la liste de ses produits favoris

-Si un produit favori est vendu, il demeure visible dans la liste avec son état actuel

-L’ajout ou le retrait d’un favori ne modifie pas le comportement actuel des routes existantes
---

## Story 2 – Consulter ses ventes
### Titre : Voir les produits que j’ai vendus

En tant que vendeur, je veux consulter la liste de mes produits vendus afin de garder un aperçu de mes ventes.

**Critères d’acceptation :**

-Le vendeur peut consulter la liste de ses produits vendus

-Chaque produit de la liste affiche au minimum son titre, le nom de l’acheteur retenu et le montant final

-Si aucun produit n’a été vendu, une liste vide est retournée

-Les produits non vendus n’apparaissent pas dans cette liste

-Cette fonctionnalité ne modifie pas le comportement actuel des routes existantes

---

## Story 3 – Recevoir une notification pour une offre
### Titre : Être averti lorsqu’un acheteur fait une offre

En tant que vendeur, je veux être averti lorsqu’un acheteur fait une offre sur un de mes produits afin de suivre l’activité sur mes annonces.

**Critères d'acceptation :**

-Lorsqu’une offre est créée, une notification est associée au vendeur du produit concerné

-Le vendeur peut consulter la liste de ses notifications

-Chaque notification affiche au minimum le produit concerné, le nom de l’acheteur et le montant proposé

-Si aucune notification n’est disponible, une liste vide est retournée

-La création d’une offre conserve son fonctionnement actuel

---

## Story 4 – Rechercher un produit
### Titre : Chercher un produit avec des mots-clés

En tant qu’acheteur, je veux rechercher un produit avec des mots-clés afin de trouver plus rapidement ce qui
m’intéresse.

**Critères d'acceptation :**

-L’acheteur peut saisir un ou plusieurs mots-clés pour effectuer une recherche

-La recherche prend en compte au minimum le titre et la description du produit

-Seuls les produits correspondant aux mots-clés saisis sont retournés

-Si aucun produit ne correspond à la recherche, une liste vide est retournée

-Cette fonctionnalité ne modifie pas le comportement actuel des routes existantes

---


## Déclaration d'utilisation de l'IA:

**Outils d'IA utilisés :**
L’intelligence artificielle a été employée à titre d’outil d’assistance dans le but de proposer une implémentation à la fois simple et claire, ainsi que de reformuler certaines descriptions de classes et de fonctionnalités de manière plus concise. Le code ainsi suggéré a fait l’objet d’une révision, d’une adaptation et d’une validation rigoureuses par l’équipe, afin d’en assurer la conformité aux exigences du travail pratique, à l’architecture du projet ainsi qu’aux bonnes pratiques de développement logiciel.
