# Campus Eco-Responsable - Sprint 1
ENSA Beni Mellal | Module Agile Scrum

## Lancement en 4 etapes

### 1. Creer la base PostgreSQL
Dans pgAdmin : CREATE DATABASE campus_eco;

### 2. Modifier application.properties
spring.datasource.password=VOTRE_MOT_DE_PASSE

### 3. Lancer Spring Boot
mvn spring-boot:run
Ou : Run dans IntelliJ sur CampusEcoApplication.java

### 4. Ouvrir le navigateur
http://localhost:8080

## Routes API
GET    /api/signalements              -> liste (US-02)
POST   /api/signalements              -> creer (US-01)
PATCH  /api/signalements/{id}/statut  -> modifier statut (US-03)

## Sprint 1 - US implementees
[x] US-01 : Soumettre un signalement (5 SP)
[x] US-02 : Consulter la liste (3 SP)
Total : 8 Story Points
