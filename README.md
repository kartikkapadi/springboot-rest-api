# Spring Boot REST API

## Overview

This project is a RESTful API developed using Spring Boot. It provides CRUD (Create, Read, Update, Delete) operations for managing data through HTTP requests and responses.

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL / MySQL
* Maven
* REST API
* Postman

## Features

* Create new records
* Retrieve all records
* Retrieve record by ID
* Update existing records
* Delete records
* Exception handling
* Layered architecture (Controller, Service, Repository)

## Project Structure

src/main/java
├── controller
├── service
├── repository
├── entity
└── exception

## API Endpoints

| Method | Endpoint       | Description      |
| ------ | -------------- | ---------------- |
| POST   | /save          | Create Record    |
| GET    | /findAll       | Get All Records  |
| GET    | /findById/{id} | Get Record By ID |
| PUT    | /update        | Update Record    |
| DELETE | /delete/{id}   | Delete Record    |

## Setup Instructions

1. Clone the repository

   ```bash
   git clone https://github.com/kartikkapadi/springboot-rest-api.git
   ```

2. Open the project in your IDE.

3. Configure database settings in `application.properties`.

4. Run the application.

5. Test APIs using Postman.

## Author

Pradip Thanage

## License

This project is developed for learning and educational purposes.
