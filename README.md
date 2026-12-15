# Spring Core – Dependency Injection

A collection of Java projects demonstrating Spring Core concepts, including Inversion of Control (IoC), Dependency Injection (DI), Autowiring, and different approaches to Spring Bean configuration.

## Technologies Used

- Java
- Spring Framework (Spring Core & Spring Context)
- Maven
- XML Configuration
- Java-Based Configuration
- Eclipse IDE

## Project Structure

```text
Spring-Core-Dependency-Injection/
│
├── Spring_DI/
├── Spring_DI_AutoWiring/
├── Spring_DI_Autowiring_XML/
├── Spring_DI_J/
├── .gitignore
└── README.md
```

## Modules Overview

| Module | Description |
|--------|-------------|
| Spring_DI | Demonstrates the fundamentals of Dependency Injection |
| Spring_DI_AutoWiring | Demonstrates annotation-based autowiring |
| Spring_DI_Autowiring_XML | Demonstrates XML-based autowiring |
| Spring_DI_J | Demonstrates Java-based Spring configuration |

## Concepts Covered

### 1. Inversion of Control (IoC)
- Spring IoC Container
- Bean creation and management
- ApplicationContext

### 2. Dependency Injection (DI)
- Constructor Injection
- Setter Injection
- Field Injection
- Loose Coupling

### 3. Autowiring
- Autowiring by Name
- Autowiring by Type
- Constructor Autowiring
- Annotation-Based Autowiring

### 4. Spring Configuration
- XML-Based Configuration
- Annotation-Based Configuration
- Java-Based Configuration

## Important Spring Annotations

| Annotation | Purpose |
|------------|---------|
| `@Component` | Marks a class as a Spring-managed component |
| `@Autowired` | Automatically injects dependencies |
| `@Qualifier` | Selects a specific matching bean |
| `@Primary` | Specifies the preferred bean |
| `@Configuration` | Declares a Java configuration class |
| `@Bean` | Registers a bean in the Spring container |
| `@ComponentScan` | Scans packages for Spring components |

## Dependency Injection Workflow

```mermaid
flowchart TD
    A[Application Starts] --> B[Spring IoC Container]
    B --> C{Configuration Type}
    C --> D[XML Configuration]
    C --> E[Annotation Configuration]
    C --> F[Java Configuration]
    D --> G[Register Bean Definitions]
    E --> G
    F --> G
    G --> H[Create Beans and Inject Dependencies]
    H --> I[Initialize Beans]
    I --> J[Application Uses Beans]
```

## How to Run

### Prerequisites

- JDK 17 recommended
- Apache Maven
- Eclipse IDE or IntelliJ IDEA

### 1. Clone the Repository

```bash
git clone https://github.com/MukeswarReddyDev/Spring-Core-Dependency-Injection.git
```

### 2. Navigate to the Repository

```bash
cd Spring-Core-Dependency-Injection
```

### 3. Import into Eclipse

- Open Eclipse IDE.
- Select File → Import.
- Select Maven → Existing Maven Projects.
- Browse to the cloned repository.
- Select the required Maven projects.
- Click Finish.

### 4. Build an Individual Project

```bash
cd Spring_DI
mvn clean install
```

### 5. Run the Application

Open the corresponding main class and select **Run As → Java Application**.

## Learning Objectives

- Understand how the Spring IoC container manages objects.
- Implement different types of Dependency Injection.
- Understand the differences between tight coupling and loose coupling.
- Configure Spring Beans using XML, annotations, and Java.
- Understand how Spring resolves dependencies.
- Develop maintainable and loosely coupled Java applications.

## Author

**Mukeswar Reddy**

[GitHub](https://github.com/MukeswarReddyDev)
