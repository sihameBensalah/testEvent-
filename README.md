Description

API Spring Boot pour gérer des événements 

Rôles disponibles :

USER

MANAGER

ADMIN

Chaque rôle a des permissions spécifiques sur les événements.

Technologies

Java 17

Spring Boot

Spring Security

Spring Data JPA

H2 Database

Maven

Lancer le projet
mvn clean install
mvn spring-boot:run


Application :

http://localhost:8080

Base de données H2

Console :

http://localhost:8080/h2




Admin par défaut

Créés automatiquement au démarrage :

Rôle	Email	Password
ADMIN	admin@mail.com
	123456

Authentification

Login :

POST /auth/login

{
  "email": "admin@mail.com",
  "password": "123456"
}

Endpoints principaux
Events

Créer un événement :

POST /events


Lister les événements :

GET /events


Voir un événement :

GET /events/{id}


Modifier un événement :

PUT /events/{id}


Changer le statut :

PATCH /events/{id}/status

{
  "newStatus": "SUBMITTED"
}
