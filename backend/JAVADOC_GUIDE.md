# Javadoc Documentation Guide

## Generating Javadoc

To generate HTML Javadoc documentation for the entire project:

\`\`\`bash
mvn javadoc:javadoc
\`\`\`

The generated documentation will be available in: `target/site/apidocs/index.html`

## Javadoc Standards Used

### Class-Level Documentation

Every class includes:
- Brief description of the class purpose
- OOP principles or design patterns demonstrated
- @author tag
- @version tag
- @since tag

Example:
\`\`\`java
/**
 * Abstract base class representing a User in the system.
 * Demonstrates OOP principles: Encapsulation and Abstraction.
 * 
 * @author Medical Appointment System
 * @version 1.0
 * @since 2025-01-21
 */
public abstract class User {
    // ...
}
\`\`\`

### Method-Level Documentation

Every public method includes:
- Brief description of what the method does
- @param tags for all parameters
- @return tag if method returns a value
- @throws tag for exceptions

Example:
\`\`\`java
/**
 * Create a new user in the database
 * 
 * @param user User to create
 * @return Created user with ID
 * @throws RuntimeException if database operation fails
 */
public User create(User user) {
    // ...
}
\`\`\`

### Field Documentation

Important fields include brief descriptions:
\`\`\`java
/**
 * Singleton instance of DatabaseConnection
 */
private static DatabaseConnection instance;
\`\`\`

## Viewing Javadoc

1. Generate Javadoc: `mvn javadoc:javadoc`
2. Open `target/site/apidocs/index.html` in a browser
3. Navigate through packages and classes
4. View inheritance hierarchies and method details

## Javadoc for Academic Submission

The Javadoc includes:
- Complete API documentation
- OOP principles explained in class comments
- Design pattern implementations highlighted
- Method contracts clearly defined
- Package-level documentation

This comprehensive documentation satisfies academic requirements for well-documented code.
