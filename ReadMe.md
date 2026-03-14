# Custom Logger Framework

A lightweight, reusable logging framework built in Java, designed for seamless integration into various Java applications, including Spring Boot and standalone projects. This framework employs design patterns like Factory and Strategy to provide flexible, thread-safe logging capabilities.

## Table of Contents

- [Project Overview](#project-overview)
- [Architecture Design](#architecture-design)
- [Why ConcurrentHashMap<String, Logger>](#why-concurrenthashmapstring-logger)
- [Why String.valueOf(clazz) as Key](#why-stringvalueofclazz-as-key)
- [How LoggerFactory Works](#how-loggerfactory-works)
- [How Formatter Works](#how-formatter-works)
- [How Writer Works](#how-writer-works)
- [Building the JAR](#building-the-jar)
- [Using the JAR in Another Project](#using-the-jar-in-another-project)
- [Adding JAR in Maven Project using systemPath](#adding-jar-in-maven-project-using-systempath)
- [Example Usage in Spring Boot](#example-usage-in-spring-boot)
- [Example Usage in Service Class](#example-usage-in-service-class)
- [Example Log Output](#example-log-output)
- [Future Improvements](#future-improvements)

## Project Overview

The Custom Logger Framework is a Java-based logging utility packaged as a JAR file, enabling developers to incorporate custom logging into their applications. It supports multiple log levels (INFO, DEBUG, ERROR, WARN), uses a factory pattern for logger creation, and implements strategy patterns for formatting and writing logs. The framework is thread-safe, class-based, and optimized for performance in concurrent environments.

Key features:
- Factory-based logger instantiation
- Thread-safe logger management
- Configurable log formatting
- Extensible writer strategies
- Easy integration with Maven projects

## Architecture Design

The framework follows a modular architecture with the following packages:

- **factory**: Contains `LoggerFactory` for creating logger instances.
- **formatter**: Defines formatting strategies, e.g., `SimpleFormatter`.
- **writer**: Implements output strategies, e.g., `ConsoleWriter`.
- **logger**: Core logger classes like `CustomLogger` and `SimpleLogger`.
- **model**: Data models such as `LogEvent`.
- **level**: Enumerations for log levels like `LoggerLevel`.
- **helper**: Utility classes, e.g., `GetCallerFileName`.

The design leverages:
- **Factory Pattern**: For logger creation.
- **Strategy Pattern**: For formatting and writing logs.
- **Singleton-like Management**: Via `ConcurrentHashMap` for logger instances.

## Why ConcurrentHashMap<String, Logger>

`ConcurrentHashMap<String, CustomLogger>` is used to manage logger instances because it provides thread-safe operations without the need for external synchronization. In multi-threaded applications, such as web servers or concurrent services, multiple threads may attempt to access or create loggers simultaneously. `ConcurrentHashMap` ensures that these operations are atomic and safe, preventing race conditions and improving performance compared to synchronized `HashMap`.

## Why String.valueOf(clazz) as Key

The key in the `ConcurrentHashMap` is generated using `String.valueOf(clazz)`, where `clazz` is the `Class` object. This converts the class to its fully qualified name (e.g., "com.example.MyClass"), ensuring each class gets a unique logger instance. Using the class name as a string key allows for efficient lookups and prevents duplicate loggers for the same class, while maintaining simplicity and readability.

## How LoggerFactory Works

`LoggerFactory` is the entry point for obtaining logger instances. It uses a `ConcurrentHashMap` to cache loggers by class name. When `getLogger(String name)` is called:

1. It checks if a logger exists for that name.
2. If not, creates a new `CustomLogger` instance with appropriate formatter and writer.
3. Returns the cached or newly created logger.

This ensures that each class has its own logger instance, promoting organized and contextual logging.

## How Formatter Works

Formatters implement the `LogFormatter` interface and define how log messages are structured. The `SimpleFormatter` formats logs as: `timestamp | log level | class name | file name | message`.

The strategy pattern allows for easy extension; new formatters can be created by implementing `LogFormatter` and injecting them into the logger.

## How Writer Works

Writers implement the `LogWriter` interface and handle log output destinations. `ConsoleWriter` outputs to the console using `System.out.println()`.

The strategy pattern enables extensibility; future writers could target files, databases, or remote services by implementing `LogWriter`.

## Building the JAR

To build the JAR file using Maven:

```bash
mvn clean package
```

This command compiles the source code, runs tests, and packages the project into a JAR file located in the `target/` directory (e.g., `custom-logger-1.0.jar`).

## Using the JAR in Another Project

To use the Custom Logger Framework in another Java project:

1. Obtain the JAR file from the project's GitHub releases or build it locally using `mvn clean package`.
2. Add the JAR to your project's `lib/` folder.
3. Add it to your project's classpath.
4. Import the necessary classes and use `LoggerFactory.getLogger(String.valueOf(Class))` to get a logger.

## Adding JAR in Maven Project using systemPath

For Maven projects, add the JAR as a system dependency in your `pom.xml`:

```xml
<dependency>
    <groupId>org.logger</groupId>
    <artifactId>custom-logger</artifactId>
    <version>1.0</version>
    <scope>system</scope>
    <systemPath>${project.basedir}/lib/custom-logger-1.0.jar</systemPath>
</dependency>
```

Place the JAR in a `lib/` directory within your project and adjust the `systemPath` accordingly. Note: System scope dependencies are not recommended for production; consider deploying to a Maven repository.

## Example Usage in Spring Boot

In a Spring Boot application, inject the logger into a controller or service:

```java
import org.logger.factory.LoggerFactory;
import org.logger.logger.CustomLogger;

@RestController
public class MyController {

    private final CustomLogger logger = LoggerFactory.getLogger(String.valueOf(MyController.class));

    @GetMapping("/example")
    public String example() {
        logger.info("Processing request");
        return "Hello World";
    }
}
```

## Example Usage in Service Class

In a standard Java service class:

```java
import org.logger.factory.LoggerFactory;
import org.logger.logger.CustomLogger;

public class MyService {

    private final CustomLogger logger = LoggerFactory.getLogger(String.valueOf(MyService.class));

    public void performTask() {
        logger.debug("Starting task");
        // Task logic
        logger.info("Task completed");
    }
}
```

## Example Log Output

Sample console output:

```
2023-10-01 12:00:00 | INFO | com.example.MyService | MyService.java | Task completed
2023-10-01 12:00:05 | DEBUG | com.example.MyController | MyController.java | Processing request
```

## Future Improvements

- **File Logging**: Implement a `FileWriter` for persistent log storage.
- **Async Logging**: Add asynchronous logging to improve performance in high-throughput applications.
- **Configuration File**: Support external configuration (e.g., YAML/JSON) for log levels, formatters, and writers.
- **Multiple Writers**: Allow chaining multiple writers (e.g., console + file) for comprehensive logging.
