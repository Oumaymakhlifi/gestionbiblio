# 📚 Gestion de Bibliothèque - Projet Spring Boot

## 1️⃣ Contexte métier
Ce projet est une application de **gestion de bibliothèque** permettant de :
- Gérer les **auteurs** de livres,
- Gérer les **livres** disponibles,
- Gérer les **membres** de la bibliothèque,
- Gérer les **emprunts** de livres par les membres.

L’objectif est de mettre en œuvre un projet complet Spring Boot, avec une base de données H2 et des API REST testées via Postman.

---

## 2️⃣ Entités et relations

### Entités principales :
- **Author**
    - `id` : identifiant unique
    - `name` : nom de l’auteur
    - 🔗 Relation : 1 auteur → plusieurs livres

- **Book**
    - `id` : identifiant unique
    - `title` : titre du livre
    - `isbn` : numéro ISBN
    - `author` : l’auteur du livre
    - 🔗 Relation : 1 livre → plusieurs emprunts

- **Member**
    - `id` : identifiant unique
    - `fullName` : nom complet du membre
    - `email` : adresse email
    - 🔗 Relation : 1 membre → plusieurs emprunts

- **Loan**
    - `id` : identifiant unique
    - `book` : référence au livre emprunté
    - `member` : référence au membre
    - `loanDate` : date d’emprunt
    - `returnDate` : date de retour prévue

---

## 3️⃣ Diagramme relationnel (simplifié)


---

## 4️⃣ Technologies utilisées
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **Spring Validation**
- **H2 Database** (en mémoire)
- **Lombok** (simplification du code)
- **Postman** (tests des API REST)
- **Maven** (gestion du projet)

---

## 5️⃣ Configuration (application.properties)

Fichier : `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:h2:mem:gestionbiblio
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
server.port=8080
