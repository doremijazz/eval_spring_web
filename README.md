# Distopia

## 1. Présentation du projet

Distopia est une application web permettant de consulter les cinémas, les films et les séances disponibles dans différentes villes.

L'application permet aux utilisateurs de réserver des places de cinéma et aux administrateurs de gérer le parc cinématographique.

Ce projet est réalisé dans le cadre de la formation Concepteur Développeur d'Applications (CDA) auprès de FMS.

## 2. Fonctionnalités

### Visiteur

- Consulter les films disponibles.
- Consulter les villes.
- Rechercher une ville par mot-clé.
- Consulter les cinémas d'une ville.
- Rechercher un cinéma par mot-clé.
- Consulter les films d'un cinéma.
- Consulter les séances d'un film dans un cinéma.
- Consulter les informations d'une séance.
- Créer un compte.
- Se connecter.

### Utilisateur

- Accéder aux fonctionnalités du visiteur.
- Réserver une ou plusieurs places pour une séance.
- Consulter ses réservations.
- Annuler ses réservations.
- Se déconnecter.

### Administrateur

- Accéder aux fonctionnalités de l'utilisateur.
- Consulter le tableau de bord administrateur.
- Ajouter, modifier et supprimer des villes.
- Ajouter, modifier et supprimer des adresses.
- Ajouter, modifier et supprimer des cinémas.
- Ajouter, modifier et supprimer des films.
- Ajouter, modifier et supprimer des séances.
- Consulter et supprimer les réservations.

## 3. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 17 | Langage de programmation |
| Spring Boot | Framework de développement |
| Spring Web MVC | Gestion des requêtes HTTP |
| Spring Data JPA | Accès à la base de données |
| Spring Security | Authentification et autorisations |
| Thymeleaf | Génération des pages HTML |
| Thymeleaf Layout Dialect | Gestion du layout |
| Bootstrap | Mise en forme des interfaces |
| MariaDB | Base de données relationnelle |
| Lombok | Réduction du code répétitif |
| Jakarta Validation | Validation des données |
| Maven | Gestion des dépendances |
| PlantUML | Réalisation des diagrammes UML |
| Git | Gestion des versions |

## 4. Architecture du projet

Le projet utilise une architecture MVC organisée en plusieurs couches.

- **Entities** : classes représentant les données de l'application.
- **DAO** : interfaces permettant d'accéder à la base de données.
- **Business** : services contenant les traitements métier.
- **Web** : contrôleurs permettant de traiter les requêtes HTTP.
- **Templates** : interfaces HTML utilisant Thymeleaf.
- **Config** : configuration de l'application, sécurité et initialisation des données.

### Fonctionnement de l'architecture

Utilisateur → View → Controller → Service → Repository → Base de données

Les contrôleurs récupèrent les requêtes des utilisateurs et utilisent les services pour effectuer les traitements nécessaires.

Les services utilisent les repositories pour accéder aux données enregistrées dans la base de données.

Les contrôleurs transmettent ensuite les données aux vues HTML.

## 5. Arborescence du projet

```text
SpringDistopiaMvc/
├── docs/
│   └── conception/
│       ├── exports/
│       └── Diagrammes UML
├── src/
│   └── main/
│       ├── java/
│       │   └── fr/fms/SpringDistopiaMvc/
│       │       ├── entities/
│       │       ├── dao/
│       │       ├── business/
│       │       ├── web/
│       │       └── config/
│       └── resources/
│           ├── static/
│           ├── templates/
│           │   ├── admin/
│           │   │   ├── addresses/
│           │   │   ├── bookings/
│           │   │   ├── cities/
│           │   │   ├── cinemas/
│           │   │   ├── movies/
│           │   │   ├── screenings/
│           │   │   └── index.html
│           │   ├── bookings/
│           │   ├── cities/
│           │   ├── cinemas/
│           │   ├── movies/
│           │   ├── screenings/
│           │   ├── index.html
│           │   ├── layout.html
│           │   ├── login.html
│           │   └── register.html
│           └── application.properties
├── .gitignore
├── pom.xml
├── requirements.txt
└── README.md
```

## 6. Base de données

La base de données utilisée est MariaDB.

Nom de la base de données : `distopia`.

### Tables

| Table | Description |
|---|---|
| user | Utilisateurs |
| city | Villes |
| address | Adresses |
| cinema | Cinémas |
| movie | Films |
| screening | Séances |
| booking | Réservations |

### Relations entre les entités

- Une ville peut posséder plusieurs adresses.
- Une adresse appartient à une ville.
- Un cinéma possède une adresse.
- Un cinéma peut proposer plusieurs séances.
- Un film peut être associé à plusieurs séances.
- Une séance concerne un seul film.
- Une séance se déroule dans un seul cinéma.
- Un utilisateur peut effectuer plusieurs réservations.
- Une réservation appartient à un seul utilisateur.
- Une réservation concerne une seule séance.
- Une séance peut être associée à plusieurs réservations.

## 7. Conception

Les documents de conception sont disponibles dans le dossier `docs/conception/`.

Ils permettent de représenter les fonctionnalités, les données et le fonctionnement de l'application.

### Diagramme de cas d'utilisation

Le diagramme de cas d'utilisation représente les différents acteurs et les fonctionnalités auxquelles ils peuvent accéder.

![Diagramme de cas d'utilisation](docs/conception/exports/user_case.svg)

### Diagramme de classes

Le diagramme de classes représente les classes, leurs attributs, leurs méthodes et leurs relations.

![Diagramme de classes](docs/conception/exports/class.svg)

### Diagramme de séquence

Le diagramme de séquence représente les échanges entre les différentes couches de l'application lors de la création d'une réservation.

![Diagramme de séquence](docs/conception/exports/sequence.svg)

## 8. Installation du projet

### 8.1. Prérequis

- Java JDK 17
- Apache Maven
- MariaDB
- Git

Les prérequis techniques sont également disponibles dans le fichier [requirements.txt](requirements.txt).

### 8.2. Récupération du projet

Cloner le dépôt Git puis ouvrir le dossier du projet dans un environnement de développement.

### 8.3. Création de la base de données

Se connecter à MariaDB depuis le terminal :

```bash
mariadb -u root -p
```

Créer la base de données :

```sql
CREATE DATABASE IF NOT EXISTS distopia;
```

Vérifier la création de la base de données :

```sql
SHOW DATABASES;
```

Sélectionner la base de données :

```sql
USE distopia;
```

Quitter MariaDB :

```sql
EXIT;
```

### 8.4. Configuration de la connexion

Configurer le fichier :

`src/main/resources/application.properties`

```properties
spring.application.name=SpringDistopiaMvc

spring.datasource.url=jdbc:mariadb://localhost:3306/distopia
spring.datasource.username=VOTRE_UTILISATEUR
spring.datasource.password=VOTRE_MOT_DE_PASSE

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Remplacer les identifiants par ceux de votre installation MariaDB.

### 8.5. Installation des dépendances

Les dépendances sont définies dans le fichier `pom.xml`.

Maven permet de les télécharger automatiquement.

```bash
mvn dependency:resolve
```

### 8.6. Compilation du projet

```bash
mvn clean compile
```

### 8.7. Lancement de l'application

```bash
mvn spring-boot:run
```

L'application est accessible depuis un navigateur à l'adresse :

http://localhost:8080

## 9. Initialisation des données

La classe `IniData` permet d'initialiser la base de données avec des données de démonstration.

Les données comprennent :

- Des villes.
- Des adresses.
- Des cinémas.
- Des films.
- Des séances.
- Un compte administrateur.
- Un compte utilisateur.
- Des réservations.

L'initialisation permet de disposer de données pour vérifier le fonctionnement de l'application.

## 10. Correspondance entre les contrôleurs, les routes et les vues

### Pages publiques

| Contrôleur | Méthode HTTP | Route | Vue HTML |
|---|---|---|---|
| HomeController | GET | `/` | index.html |
| CityController | GET | `/cities` | cities/index.html |
| CityController | GET | `/cities/{id}/cinemas` | cinemas/index.html |
| CinemaController | GET | `/cinemas/{id}` | cinemas/details.html |
| CinemaController | GET | `/cinemas/{id}/movies` | movies/index.html |
| MovieController | GET | `/movies/{id}` | movies/details.html |
| MovieController | GET | `/movies/{id}/screenings` | screenings/index.html |
| ScreeningController | GET | `/screenings/{id}` | screenings/details.html |
| UserController | GET | `/login` | login.html |
| UserController | GET | `/register` | register.html |
| UserController | POST | `/register` | Redirection |

### Réservations

| Contrôleur | Méthode HTTP | Route | Vue HTML |
|---|---|---|---|
| BookingController | GET | `/bookings` | bookings/index.html |
| BookingController | GET | `/bookings/new` | bookings/add.html |
| BookingController | POST | `/bookings/new` | Redirection |
| BookingController | POST | `/bookings/{id}/delete` | Redirection |

### Administration

Toutes les routes d'administration sont gérées par AdminController.

| Méthode HTTP | Route | Vue HTML |
|---|---|---|
| GET | `/admin` | admin/index.html |
| GET | `/admin/cities` | admin/cities/index.html |
| GET | `/admin/cities/add` | admin/cities/add.html |
| POST | `/admin/cities/add` | Redirection |
| GET | `/admin/cities/{id}/edit` | admin/cities/edit.html |
| POST | `/admin/cities/{id}/edit` | Redirection |
| POST | `/admin/cities/{id}/delete` | Redirection |
| GET | `/admin/addresses` | admin/addresses/index.html |
| GET | `/admin/addresses/add` | admin/addresses/add.html |
| POST | `/admin/addresses/add` | Redirection |
| GET | `/admin/addresses/{id}/edit` | admin/addresses/edit.html |
| POST | `/admin/addresses/{id}/edit` | Redirection |
| POST | `/admin/addresses/{id}/delete` | Redirection |
| GET | `/admin/cinemas` | admin/cinemas/index.html |
| GET | `/admin/cinemas/add` | admin/cinemas/add.html |
| POST | `/admin/cinemas/add` | Redirection |
| GET | `/admin/cinemas/{id}/edit` | admin/cinemas/edit.html |
| POST | `/admin/cinemas/{id}/edit` | Redirection |
| POST | `/admin/cinemas/{id}/delete` | Redirection |
| GET | `/admin/movies` | admin/movies/index.html |
| GET | `/admin/movies/add` | admin/movies/add.html |
| POST | `/admin/movies/add` | Redirection |
| GET | `/admin/movies/{id}/edit` | admin/movies/edit.html |
| POST | `/admin/movies/{id}/edit` | Redirection |
| POST | `/admin/movies/{id}/delete` | Redirection |
| GET | `/admin/screenings` | admin/screenings/index.html |
| GET | `/admin/screenings/add` | admin/screenings/add.html |
| POST | `/admin/screenings/add` | Redirection |
| GET | `/admin/screenings/{id}/edit` | admin/screenings/edit.html |
| POST | `/admin/screenings/{id}/edit` | Redirection |
| POST | `/admin/screenings/{id}/delete` | Redirection |
| GET | `/admin/bookings` | admin/bookings/index.html |
| POST | `/admin/bookings/{id}/delete` | Redirection |

## 11. Sécurité

La sécurité de l'application est gérée par Spring Security.

### Authentification

L'utilisateur peut créer un compte puis se connecter à l'aide de son identifiant et de son mot de passe.

Les mots de passe sont encodés avec BCrypt avant leur enregistrement dans la base de données.

### Autorisations

| Fonctionnalité | Visiteur | USER | ADMIN |
|---|---|---|---|
| Consultation des informations | Oui | Oui | Oui |
| Recherche par mot-clé | Oui | Oui | Oui |
| Réservation de places | Non | Oui | Oui |
| Consultation de ses réservations | Non | Oui | Oui |
| Annulation de ses réservations | Non | Oui | Oui |
| Accès à l'administration | Non | Non | Oui |
| Gestion du parc cinématographique | Non | Non | Oui |
| Gestion de toutes les réservations | Non | Non | Oui |

Un utilisateur ne peut consulter et annuler que ses propres réservations depuis son espace personnel.

Les routes commençant par `/admin` sont réservées aux administrateurs.

Les routes commençant par `/bookings` nécessitent une authentification avec le rôle USER ou ADMIN.

## 12. Règles de gestion

- Un identifiant utilisateur doit être unique.
- Un utilisateur doit être connecté pour effectuer une réservation.
- Une réservation doit contenir au minimum une place.
- Une séance passée ne peut pas être réservée.
- Une séance est associée à un film et à un cinéma.
- Un cinéma est associé à une adresse.
- Une adresse est associée à une ville.
- Un utilisateur ne peut pas annuler la réservation d'un autre utilisateur.
- Seul un administrateur peut gérer le parc cinématographique.
- La suppression d'une donnée utilisée par une autre entité doit respecter les contraintes d'intégrité de la base de données.
- La page d'accueil affiche cinq lignes par page.
- Les séances d'un film sont affichées par ordre chronologique.

## 13. Vérification du fonctionnement

Les fonctionnalités de l'application peuvent être vérifiées manuellement depuis le navigateur.

### Pages publiques

- Vérifier l'affichage de la page d'accueil.
- Vérifier la pagination.
- Vérifier la recherche des villes.
- Vérifier la recherche des cinémas.
- Vérifier l'affichage des films.
- Vérifier l'affichage des séances.

### Authentification

- Vérifier la création d'un compte.
- Vérifier la connexion.
- Vérifier la déconnexion.
- Vérifier le refus d'un mot de passe incorrect.
- Vérifier les droits d'accès selon le rôle.

### Réservations

- Vérifier la création d'une réservation.
- Vérifier le nombre de places réservées.
- Vérifier l'affichage des réservations personnelles.
- Vérifier l'annulation d'une réservation.
- Vérifier qu'un visiteur est redirigé vers la connexion.
- Vérifier qu'un utilisateur ne peut pas annuler la réservation d'un autre utilisateur.

### Administration

- Vérifier l'affichage du tableau de bord.
- Vérifier l'ajout des données.
- Vérifier la modification des données.
- Vérifier la suppression des données.
- Vérifier la gestion des réservations.
- Vérifier qu'un utilisateur non administrateur ne peut pas accéder aux pages d'administration.

Aucun test automatisé n'est actuellement implémenté dans le projet.

## 14. Améliorations possibles

- Ajouter des tests automatisés.
- Ajouter la gestion des salles de cinéma.
- Ajouter la capacité maximale des salles.
- Gérer le nombre de places disponibles.
- Ajouter les affiches des films.
- Ajouter la gestion des tarifs.
- Ajouter le paiement en ligne.
- Envoyer un mail de confirmation de réservation.
- Ajouter des filtres de recherche supplémentaires.
- Améliorer l'accessibilité des interfaces.
- Améliorer la gestion des erreurs.

## 15. Auteur

**Anaïs Binet**

Formation Concepteur Développeur d'Applications (CDA)

FMS - 2026