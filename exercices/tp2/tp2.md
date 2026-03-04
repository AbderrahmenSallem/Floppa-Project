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
  
## Analyse de formatage : 
Nous utilisons le plugin Spotless pour vérifier le formatage.
Commande Maven : 
```mvn spotless:check```  et ```mvn spotless:apply``` .

## Déclaration d'utilisation de l'IA:
L’intelligence artificielle a été utilisée comme outil d’assistance pour proposer une implémentation la plus simple et claire possible, ainsi que pour reformuler certaines descriptions de classes et de fonctionnalités de manière plus concise. Le code suggéré a été relu, adapté et validé manuellement par l’équipe afin de s’assurer qu’il respecte les exigences du TP, l’architecture du projet et les bonnes pratiques de développement.




