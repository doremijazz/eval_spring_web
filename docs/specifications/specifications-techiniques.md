# Parc de cinémas Distopia – Spécifications techniques

## 1. Environnement de développement

| Technologie | Version | Utilisation |
|---|---|---|
| Java | 17 | Langage de programmation principal. |
| Maven | 3.x | Gestion des dépendances et compilation du projet. |
| Spring Boot | 4.2.0 | Framework de développement de l'application web. |

## 2. Back-end

| Technologie | Utilisation |
|---|---|
| Spring Web | Gestion des requêtes HTTP, des routes et des contrôleurs MVC. |
| Spring Security | Gestion de l'authentification et des autorisations. |
| Spring Data JPA | Gestion de la persistance des données et des opérations CRUD. |
| Hibernate | Mapping objet-relationnel (ORM). |
| Lombok | Génération automatique des constructeurs, getters et setters. |
| Jakarta Validation | Validation des données et des formulaires. |

## 3. Front-end

| Technologie | Utilisation |
|---|---|
| HTML5 | Structuration des pages web. |
| CSS3 | Mise en forme des interfaces graphiques. |
| Thymeleaf | Génération dynamique des pages HTML côté serveur. |
| Thymeleaf Layout Dialect | Mutualisation des structures de pages et des composants communs. |
| Bootstrap | Création d'interfaces graphiques responsives. |

## 4. Base de données

| Technologie | Utilisation |
|---|---|
| MariaDB | Système de gestion de base de données relationnelle (SGBDR). |
| SQL | Création, manipulation et interrogation des données. |
| MariaDB JDBC Driver | Connexion entre l'application Java et la base de données. |

## 5. Tests et qualité logicielle

| Technologie | Utilisation |
|---|---|
| Spring Boot Test | Configuration et exécution des tests automatisés. |
| Tests JPA | Vérification des repositories et de la persistance des données. |
| Tests Thymeleaf | Vérification du rendu des vues. |
| Tests Web MVC | Vérification des contrôleurs, des routes et des réponses HTTP. |
| Spring Security Test | Vérification des droits d'accès et des autorisations. |

## 6. Architecture logicielle

L'application repose sur une architecture MVC (Modèle-Vue-Contrôleur)
associée à une architecture en couches.

| Couche | Responsabilité |
|---|---|
| Entities | Représentation des données métier. |
| DAO | Repository / Accès aux données persistantes. |
| Bussines | Service / Gestion de la logique métier. |
| Web | Controleur / Traitement des requêtes HTTP. |
| Config | Initialisation des données et de la sécurité |
