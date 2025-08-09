# gs-rest-service-initial

Projet Spring Boot initial pour l'apprentissage des services REST - Version de départ avec interface graphique Swing.

## 📋 Description

Ce projet est configuré comme une application Spring Boot mais contient actuellement une interface graphique Java Swing pour la gestion d'équipements électriques. Il sert de point de départ pour l'apprentissage du développement de services REST.

## 🛠️ Technologies

- **Java**: 17
- **Spring Boot**: 3.3.0
- **Maven**: Gestionnaire de build
- **Gradle**: Alternative de build
- **Swing**: Interface graphique actuelle

## 📁 Structure

```
gs-rest-service-initial/
├── pom.xml                      # Configuration Maven
├── build.gradle                 # Configuration Gradle  
├── src/main/java/
│   ├── com/example/             # Package Spring Boot (vide)
│   ├── interfacegraphique/      # Interface utilisateur
│   │   └── FenetrePrincipale.java
│   └── materiels/               # Modèles métier
│       └── Alimentations.java
└── src/main/resources/
    └── application.properties   # Configuration Spring
```

## 🚀 Démarrage

### Avec Maven
```bash
cd gs-rest-service-initial
./mvnw compile exec:java -Dexec.mainClass="interfacegraphique.FenetrePrincipale"
```

### Avec Gradle
```bash
cd gs-rest-service-initial
./gradlew compileJava
```

### Interface Swing
L'application lance une fenêtre Java Swing simple qui affiche le nom d'une alimentation électrique.

## 📊 Classes Principales

### Alimentations.java
Modèle de données pour équipements électriques :
- **tension**: 220V (défaut)
- **intensite**: 15A (défaut) 
- **puissance**: 12W (défaut)
- **nom**: Nom de l'alimentation

### FenetrePrincipale.java
Interface graphique Swing basique avec fenêtre de 400x100 pixels.

## 🎯 Objectif Pédagogique

Ce projet sert de base pour apprendre à :
1. Transformer une application Java standard en service REST
2. Utiliser les annotations Spring Boot
3. Créer des controllers REST
4. Gérer la persistence des données

## ⚡ Prochaines Étapes

Pour transformer ce projet en service REST :
1. Créer un `@RestController` 
2. Ajouter des endpoints `@GetMapping`, `@PostMapping`
3. Utiliser `@RequestBody` et `@ResponseBody`
4. Configurer une base de données
5. Implémenter les opérations CRUD

## 🧪 Tests

```bash
# Exécuter les tests
./mvnw test

# Ou avec Gradle
./gradlew test
```

---

**Point de départ pour apprendre Spring Boot REST** 🌱
