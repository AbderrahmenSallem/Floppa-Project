# Floppa

## Requis

- Java 21
- Maven 3.x

## Commandes

### Installation et compilation

Télécharge toutes les dépendances et compile le projet :

```
mvn clean install
```
```
mvn compile
```

### Exécution

```
mvn exec:java
```

### Formatage du code 
Vérifie que le code respecte les règles de formatage définies par le projet :
```
mvn spotless:check
```
Vérifie que le code respecte les règles de formatage définies par le projet :
```
mvn spotless:apply
```