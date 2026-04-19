# CSD214 w26 Lecture 8 Starter App
- [Lecture 8...](https://docs.google.com/document/d/1DqL55GGoQbX6LO9NgkX5eCzmMfDRyoH_PEh4T4bo9QQ/edit?usp=sharing)

# Reflection Questions
## The Vanishing Act: In Lab 5, we had to write logic for every repository. In Lab 6, we just wrote an interface. How does Spring replace the coding?
Spring utilizes Dynamic Proxies to fulfill the repository requirements. By extending JpaRepository, the framework scans method names—such as findByPriceLessThan—and automatically generates the underlying SQL and execution logic at runtime. This eliminates the need for manual boilerplate code and hand-written data-filtering loops.

## The Power of Annotations: If you forgot @Service, what would happen?
Omitting @Service prevents the Spring IoC Container from registering the class as a managed "Bean." Consequently, any attempt to inject that class via @Autowired will result in a NoSuchBeanDefinitionException during startup, causing the application to crash because the framework remains unaware of the class's existence.

## Constructor Injection vs. New: Why is it better?
Constructor Injection

## Profiles vs. Lab 5 Menu: Why is the Profile approach better for real-world deployment?
A menu-driven approach requires manual user intervention and internal logic to toggle data sources. Spring Profiles allow the entire infrastructure—including database URLs, credentials, and hardware settings—to be swapped via a single configuration line or environment variable. This enables an application to move from a local development machine to a production cloud server without the need for code changes or recompilation.

