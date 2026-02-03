# Incident Management Web Application

## Description
This project is a web-based incident management system developed as part of an academic assignment.  
The application allows users to **create, view, update, and delete incidents** through a simple and intuitive web interface.

The goal of this project was to understand the fundamentals of **server-side web development**, MVC architecture, database integration, and CRUD operations.

## Features
- Create new incidents
- View a list of incidents
- Update existing incidents
- Delete incidents
- Web interface using server-side rendering

## Technologies Used
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Thymeleaf
- Maven
- MySQL
- HTML / CSS

## Project Structure
- `src/main/java` – Java source code (controllers, services, repositories, models)
- `src/main/resources/templates` – Thymeleaf HTML templates
- `src/main/resources/application.yml` – Application configuration
- `pom.xml` – Maven dependencies and configuration

## Prerequisites
- Java JDK 17 (or compatible)
- Maven
- MySQL
- An IDE such as IntelliJ IDEA or VS Code

## Database Configuration
This project uses a MySQL database.

You will need to:
1. Create a MySQL database (for example: `IncidentsDb`)
2. Update the database configuration in `application.yml` with your own credentials if necessary

Example:
```yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/IncidentsDb
    username: root
    password: 

How to Run the Application

Clone the repository:

git clone https://github.com/mdjibrilomar/incident-management-web-app.git


Open the project in your IDE

Ensure MySQL is running and the database exists

Run the application:

mvn spring-boot:run


Access the application in your browser:

http://localhost:8080

What I Learned

Building a web application with Spring Boot

Implementing CRUD functionality

Applying MVC architecture

Connecting a Java application to a MySQL database

Using Thymeleaf for server-side rendering





Developed by Sam hendriks,Ovila contant and Mohamed Djibril Omar