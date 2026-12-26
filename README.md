# Student Management System – Spring Framework

## Project Overview
The Student Management System is a Java-based console application developed using the Spring Framework. It manages student information and performs basic CRUD operations (Create, Read, Update, Delete).

The project demonstrates Spring IoC (Inversion of Control), Spring Beans, Java-based configuration, and Constructor Dependency Injection.

## Technologies Used
- Java 25
- Spring Framework 6.2.15
- Maven
- VS Code
- ArrayList (for in-memory data storage)

## Project Features
- Add new student records
- View all students
- Search students by ID
- Update student information
- Delete student records
- Validate student details
- Handle invalid student IDs
- Prevent duplicate student IDs

## Project Structure
```text
student-management-spring
│
├── pom.xml
│
└── src
    └── main
        └── java
            └── com
                └── training
                    └── student
                        ├── Main.java
                        ├── model
                        │   └── Student.java
                        ├── repository
                        │   ├── StudentRepository.java
                        │   └── StudentRepositoryImpl.java
                        ├── service
                        │   └── StudentService.java
                        └── config
                            └── AppConfig.java
```

## How to Run the Project

### Prerequisites
- Java JDK 25
- Apache Maven 3.10.3

### Steps
1. Clone or download this repository.
2. Open the project folder in VS Code.
3. Open the terminal inside the project folder.
4. Compile the project:

```bash
mvn compile
```

5. Run the application:

```bash
mvn exec:java
```

## Concepts Demonstrated
- Spring IoC Container
- Spring Beans
- Java-based Configuration using `@Configuration` and `@Bean`
- Constructor-based Dependency Injection
- Model, Repository, and Service layers
- Input validation and exception handling

## Data Storage
Student records are stored temporarily using an ArrayList. Data is not persisted after the application is closed.

## Author
Student Management System – Spring Framework Assignment