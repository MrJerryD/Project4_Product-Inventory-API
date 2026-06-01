# Product Inventory API

A simple REST API for managing products built with Spring Boot.

---

## 📦 Description

The application allows users to create, view, update and delete products. Product data is stored in PostgreSQL and the application can be run using Docker.

---

## ✅ Features

* Create products
* View all products
* View product by id
* Update existing products
* Delete products
* Request validation
* Global exception handling
* PostgreSQL integration
* Docker support
* Layered architecture (Controller, Service, Repository)

---

## 🛠 Technologies

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Docker
* Docker Compose
* Maven
* Hibernate

---

## ▶️ Prerequisites

Before running the project, make sure you have :

* Java
* Openjdk 27-ea-trixie
* Docker latest

---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/MrJerryD/Project4_Product-Inventory-API.git
```

2. Build the project:

```bash
./mvnw clean package -DskipTests
```

3. Go to (cd docker) and start the application:

```bash
docker compose up -d
```

4. Check that containers are running:

```bash
docker ps
```

5. Test the API (you can use Postman):

```text
http://localhost:8080/api/products
```

---

## 🏗 Design Decisions

* The application follows a layered architecture (Controller, Service, Repository, Entity, Exception Handler).
* PostgreSQL was chosen as the database.
* Docker is used to run the application locally.
* Validation and global exception handling were added to improve API reliability and provide appropriate HTTP responses (200, 201, 400, 404, 500).
