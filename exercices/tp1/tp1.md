# Conventions et bonnes pratiques de développement

Ce document présente les conventions et les bonnes pratiques que nous appliquons en équipe afin d’assurer la qualité, la cohérence et la maintenabilité du code tout au long du projet.

Il couvre les aspects suivants :

## Table des matières

1. [Fichiers ignorés](#1-fichiers-ignorés)
2. [Nommage des commits](#2-nommage-des-commits)
3. [Stratégie de branchage](#3-stratégie-de-branchage)
4. [Formatage du code](#4-formatage-du-code)
5. [Révision du code](#5-révision-du-code)
6. [Planification du travail](#6-planification-du-travail)


---

## 1. Fichiers ignorés

Nous utilisons un fichier .gitignore afin d’éviter de versionner des fichiers générés automatiquement, spécifiques à l’environnement local ou inutiles pour le projet.

### Fichiers et dossiers ignorés

- Dossiers de compilation (`target/`, `build/`)
- Fichiers générés par l’IDE (`.idea/`, `.vscode/`, `*.iml`)
- Fichiers de configuration locaux
- Fichiers temporaires et fichiers de logs

### Sources

Nous nous sommes inspirés des modèles proposés par GitHub :  
https://github.com/github/gitignore

---

## 2. Nommage des commits

Nous appliquons des règles strictes pour les messages de commit afin de garantir un historique clair, lisible et cohérent.

### Règles générales

- Le type de commit est écrit en **minuscules**
- Un espace est présent entre le type et la description (`type: description`)
- La description est courte et descriptive
- La description décrit **ce qui a été fait**, et non **comment**
- Tous les commits sont rédigés en **anglais**

### Types de commits utilisés

- **feat** : ajout d’une nouvelle fonctionnalité  
- **fix** : correction d’un bug  
- **docs** : modifications de la documentation  
- **perf** : amélioration des performances sans changement fonctionnel  
- **refactor** : modification du code sans ajout de fonctionnalité ni correction de bug  
- **test** : ajout ou modification de tests  
- **style** : changements liés uniquement au style du code  

### Sources

Nous nous sommes inspirés de la convention *Conventional Commits* :  
https://www.conventionalcommits.org/

---

## 3. Stratégie de branchage

Nous utilisons une stratégie de branchage pour organiser notre travail et faciliter l’intégration des fonctionnalités. Notre approche est inspirée de **Git Flow**.

### Conventions générales

- Aucun espace dans le nom des branches
- Les noms de branches sont en **anglais**
- Format général : `type/description`

### Branches principales

- **`main`** : branche principale contenant le code officiellement intégré et remis.  
  Elle doit rester stable en tout temps.
- **`develop`** : branche d’intégration utilisée pour fusionner les fonctionnalités avant la remise finale.

### Branches de fonctionnalités

- **`feature/<nom-de-la-fonctionnalité>`** : utilisée pour développer une nouvelle fonctionnalité.

### Processus d’intégration

Nous avons utilisé deux stratégies afin de comparer leur efficacité.

#### Stratégie 1 : Branches dépendantes

Certaines fonctionnalités dépendaient d’autres fonctionnalités déjà développées.

- `feature/tp1-create-seller` développée en premier
- `feature/tp1-create-product` créée à partir de `feature/tp1-create-seller`
- `feature/tp1-get-seller` créée à partir de `feature/tp1-create-seller`

Ces branches ont été fusionnées dans `develop`, où nous avons résolu les conflits, amélioré le formatage et vérifié le respect des principes de Clean Code avant la fusion finale dans `main`.

#### Stratégie 2 : Branche indépendante

- `feature/tp1-find-seller` a été développée indépendamment
- Une fois terminée, elle a été directement fusionnée dans `develop`

### Conclusion

Nous privilégions les branches indépendantes lorsque possible, tout en utilisant des branches dépendantes lorsque les fonctionnalités sont étroitement liées.

---

## 4. Formatage du code

Afin de maintenir une base de code uniforme et lisible, nous utilisons **Spotless**, un plugin Maven, pour automatiser le formatage du code.

Cet outil nous permet :
- d’harmoniser le style du code sur l’ensemble du projet ;
- de vérifier que le code respecte les règles de formatage définies par l’équipe.

---

## 5. Révision du code

Nous suivons un processus de révision du code afin de garantir la qualité, la lisibilité et la propreté du code avant toute fusion.

Toute modification significative doit passer par une **Pull Request**.

### Structure d’une Pull Request

Chaque Pull Request doit contenir :

- **Description** :  
  Présentation claire de l’objectif de la Pull Request.

- **Modifications** :  
  Liste concise des changements effectués.

- **Issues associées** :  
  Références aux issues liées à la Pull Request.

### Langue et revue

- Les Pull Requests sont rédigées en **français**
- Chaque Pull Request est relue par **au moins un membre de l’équipe**
- Les commentaires de revue sont également en **français**

### Vérifications effectuées

- Nommage des fonctions et variables
- Absence de variables ou imports non utilisés
- Respect du formatage et des principes de Clean Code

---

## 6. Planification du travail

Nous utilisons **GitHub Projects** pour organiser et suivre l’avancement du travail.

### Organisation du tableau

Le tableau de bord contient les colonnes suivantes :
- `Backlog`
- `Ready`
- `In Progress`
- `In Review`
- `Done`

### Gestion des issues

- **Création** :  
  Chaque tâche est décrite dans une issue contenant une description claire, une checklist, des labels lorsque nécessaire et une association à une milestone.

- **Assignation** :  
  Chaque issue est assignée à un membre de l’équipe.

- **Suivi** :  
  Les issues sont déplacées dans le tableau selon leur avancement.

---

## 6.1. GitHub Project
![GitHub_Project](./images/tp1-project.png)

---

## 6.2. Milestone

  Détails du milestone du TP1 incluant les issues associées et la date de fin  
  
![GitHub_Project](./images/tp1-milestone.png)
---

## 6.3. Issues
1. Issue #Vérification de la qualité et propreté du code :
   ![Issue_1](./images/tp1-issue-1.png)

2. Issue #Bug-fix & Refactorisation et standardisation des Exception Mappers
   ![Issue_2](./images/tp1-issue-2.png)

3. Issue #Tests unitaires : création des vendeurs (POST /sellers)
   ![Issue_3](./images/tp1-issue-3.png)
---

## 6.4. Pull requests

1. Pull request de la branche feature/tp1-create-product à develop pour l'issue Feature/tp1 create product
![Pull_Request_1](./images/tp1-pr-1.png)
![Pull_Request_1](./images/tp1-review-1.png)
![Pull_Request_1](./images/tp1-review-1.1.png)

---

2. Pull request de la branche feature/tp1-get-seller à develop pour Feature/tp1 get seller 
![Pull_Request_1](./images/tp1-pr-2.png)
![Pull_Request_1](./images/tp1-review-2.png)
---

3. Pull request de la branche feature/tp1-create-seller à develop pour Feature/tp1 create seller
![Pull_Request_1](./images/tp1-pr-3.png)
![Pull_Request_1](./images/tp1-review-3.png)
---

## 6.5. Arbre de commits:

Aperçu de l'arbre des commits 

![Arbre_Commits](./images/tp1-commit-tree.png)
---

### Utilisation de ChatGPT / Copilot:

Nous avons également utilisé ChatGPT afin de concevoir une architecture logicielle robuste et adaptée aux besoins du projet, tout en validant la cohérence de nos choix techniques. Cet outil nous a aussi servi de support pour réviser et approfondir les concepts abordés dans les cours, ce qui a bonifié notre compréhension. Enfin, ChatGPT a contribué à améliorer la qualité de notre documentation en nous aidant à structurer les sections, clarifier les explications et formuler des descriptions précises et cohérentes.

---

## Sources

- GitHub Documentation  
- [Conventional Commits](https://www.conventionalcommits.org/)
- [Git Flow](https://www.atlassian.com/git/tutorials/comparing-workflows/gitflow-workflow)

