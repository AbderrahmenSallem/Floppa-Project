# TP2
# Exercices - TP2


## Github Project : Tableau Kanban 
![GitHub_Project](./images/) 

## Milestone
 ![Milestone](./images/) 

## Issues (3 exemples) :

 ### Issue # - 
   ![Issue_1](./images/) 
 
 ### Issue # - 
   ![Issue_2](./images/) 
 
 ### Issue #26 - 
   ![Issue_3](./images/) 

## Pull Requests (3 exemples) :

### PR # - 
![PR 1](./images/)
![PR 1](./images/)

### PR # -  :
![PR 2](./images/)
![PR 2](./images/)

### PR #41 - arboressance de tous le projet.
![PR 3](./images/)
![PR 3](./images/)


## Arbre de commits

**Screenshots**  
![Arbre_Commits](../images/)

# Rétrospective sur le processus

## Métriques mesurées

| Métrique | Moyenne | Minimum | Maximum |
|---|---:|---:|---:|
| Temps d’implémentation d’une issue | 171 h | 1 h | 504 h |
| Temps d’intégration d’une PR | 171 h | 53 min | 504 h |
| Nombre de personnes par issue | 1 personne | 1 personne | 1 personne |
| Nombre de relecteurs par PR | 0,67 personne | 0 personne | 1 personne |
| Issues en cours simultanément | 4 issues | 4 issues | 4 issues |
| PRs en relecture simultanément | 1 pull-request | 1 pull-request | 1 pull-request |


> Note : Les temps sont basés sur la durée écoulée de PR actuellement ouvertes (opened → maintenant). Les métriques “simultanément” proviennent du board filtré par assigné.
---

### Analyse et réflexions
Selon nous, certaines issues/PR prennent trop de temps à être terminées. Un temps idéal serait :
- Issue : ~4 h pour une tâche standard, jusqu’à 7 heures pour une feature plus large.
- PR : review + merge idéalement < 24 h (et < 4–6 h pour une petite PR) lorsque la CI est verte.

Lien taille ↔ temps :
Plus une issue/PR est grande (beaucoup de fichiers/lignes, plusieurs responsabilités), plus le temps augmente : implémentation plus longue, revue plus coûteuse, risques de conflits et aller-retours plus élevés. Des PR petites et ciblées se relisent et s’intègrent plus rapidement.

Corrélation taille-temps — améliorations :
1/ Découper les issues et limiter la taille des PR (ex. 1 endpoint = 1 PR, PR plus petites) pour accélérer la relecture et l’intégration.  
2/ Assigner un relecteur dès l’ouverture et viser une première review en < 12–24 h (reviews obligatoires).  
3/ Limiter le WIP : réduire le nombre d’issues “In progress” en parallèle afin d’éviter les PR qui stagnent et accélérer la finition.

## Architecture 
### Diagramme :
Notre diagramme d'architecture simplifié :
![Architecture](./images/)
### Décscription des rôles de classes principales:
####  :
 **Rôle:** 
 

 **Responsabilités principales :** 
   
    
####  :
  **Rôle:** 
   
  
  **Responsabilités principales :** 
  

#### :
  **Rôles :**
  
  
  **Responsabilités principales :**
  

####  :
 **Rôle:**  
 
 **Responsabilités principales :**

####  :
**Rôle de la classe :**  


 **Responsabilités principales :**


#### Explication des choix d'architecture:
##### Architecture Verticale

**Principes de Conception**


##### Relations suspectes : repérage des anomalies et pistes de résolution:
###### Complexité accrue d’intégration

  - **Problème** : 
  - **Solution potentielle** :
    
###### Difficultés de test

- **Problème** 
- **Solution potentielle** :
- 
###### Surévaluation de la centralisation autour de 

  - **Problème** : 
  - **Solution potentielle** :
    
## Déclaration d'utilisation de l'IA:

**Outils d'IA utilisés :**
  




