# Java OOP and LLD Concepts

This repository contains implementations of various Object-Oriented Programming (OOP) concepts and Low-Level Design (LLD) patterns in Java. The examples are designed to help understand core OOP principles and their practical applications in software design.

## Table of Contents

- [Core OOP Concepts](#core-oop-concepts)
- [Advanced OOP Concepts](#advanced-oop-concepts)
- [Design Patterns](#design-patterns)
- [Library Management System](#library-management-system)
- [Getting Started](#getting-started)
- [Contributing](#contributing)

## Core OOP Concepts

### 1. Access Modifiers

- Demonstrates different access levels in Java: `public`, `private`, `protected`, and default (package-private)
- Shows visibility scopes and proper encapsulation practices

### 2. Inheritance

- Basic inheritance relationships between classes
- Method overriding and the `super` keyword
- The `is-a` relationship in OOP

### 3. Polymorphism

- Method overloading (compile-time polymorphism)
- Method overriding (runtime polymorphism)
- The `instanceof` operator and type casting

### 4. Encapsulation

- Data hiding with private fields
- Public getter and setter methods
- Benefits of encapsulation in OOP

## Advanced OOP Concepts

### 1. Composition & Aggregation

- `has-a` relationship between objects
- Differences between composition and aggregation
- When to use composition over inheritance

### 2. Constructor Chaining

- Calling one constructor from another using `this()`
- Constructor overloading
- Proper initialization sequence

### 3. Copy Constructor

A copy constructor is a special constructor that initializes a new object using another object of the same class. It's particularly useful when you need to create a copy of an existing object while maintaining data integrity.

#### Key Concepts:

- **Creating a copy of an object**: The copy constructor takes an object of the same class as a parameter and copies its values to the new object.
- **Shallow vs Deep Copy**:
  - Shallow copy (default): Copies only the reference of the object, not the actual data.
  - Deep copy: Creates a new copy of the object and all objects it references.
- **Use Case**: When you need to create a new object that's a copy of an existing object but want to modify the copy without affecting the original.

#### When to Use:

- When you need a complete copy of an object
- When you want to implement defensive copying
- When working with immutable objects or when you need to create a deep copy

#### Note:

For complex objects containing mutable references, you'll need to implement deep copying manually or use serialization/cloning to ensure all nested objects are properly copied.

### 4. Method Chaining

- Fluent interface pattern
- Returning `this` for method chaining
- Building complex objects step by step

### 5. Private Constructors

- Singleton design pattern implementation
- Utility classes with private constructors
- Preventing instantiation

## Design Patterns

### 1. Singleton Pattern

- Thread-safe singleton implementation
- Lazy vs Eager initialization
- Double-checked locking

### 2. Interface Implementation

- Defining and implementing interfaces
- Multiple interface implementation
- Default and static methods in interfaces

### 3. Generic Methods

- Type parameters in methods
- Bounded type parameters
- Generic classes and methods

## Library Management System

A well-structured implementation of a Library Management System that demonstrates key Object-Oriented Programming principles and design patterns.

### Core Features

1. **Book Management**
   - Support for different types of books (physical books, e-books)
   - Track book details including title and author information
   - Support for multiple book formats (PDF, DOCX, TXT, etc.)

2. **User Management**
   - Reader profiles with reading history
   - Track which books readers are currently reading

3. **Reading Clubs**
   - Create and manage reading clubs
   - Add multiple readers to a club
   - Track reading activities within clubs

### Design Patterns and OOP Principles

#### 1. Inheritance
- `EBook` extends `Book` class, inheriting common properties while adding format-specific features
- Demonstrates the "is-a" relationship (an EBook is a Book)

#### 2. Interface Implementation
- `Readable` interface enforces the `read()` method across different book types
- Enables polymorphic behavior when handling different types of readable content

#### 3. Composition
- `Book` has-an `Author` (composition relationship)
- `ReadingClub` contains multiple `Reader` objects
- Demonstrates the "has-a" relationship

#### 4. Encapsulation
- Private fields with public getters/setters where necessary
- Controlled access to class members

### Class Structure

- **Book**
  - Base class for all book types
  - Implements `Readable` interface
  - Contains title and author information

- **EBook** (extends Book)
  - Adds file format specific properties
  - Inherits common book properties from `Book` class

- **Author**
  - Represents book authors
  - Contains author-specific information

- **Reader**
  - Represents library users
  - Tracks which book the reader is currently reading
  - Implements reading functionality

- **ReadingClub**
  - Manages groups of readers
  - Tracks club members and their reading activities

### Key Design Decisions

1. **Extensibility**
   - The system is designed to be easily extendable for new book types
   - New formats can be added by extending the `Book` class

2. **Flexibility**
   - The `Readable` interface allows for different types of readable content
   - Reading clubs can accommodate any number of readers

3. **Maintainability**
   - Clear separation of concerns between different components
   - Each class has a single responsibility

This implementation serves as an excellent example of how to structure a simple yet effective library management system using core OOP principles and design patterns.

## Getting Started

### Prerequisites

- Java JDK 8 or higher
- Maven (for dependency management, if applicable)

### Running the Examples

1. Navigate to the specific concept directory
2. Compile the Java files:
   ```
   javac *.java
   ```
3. Run the main class:
   ```
   java MainClassName
   ```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
