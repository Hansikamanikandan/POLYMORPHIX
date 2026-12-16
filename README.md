# ⚡ POLYMORPHIX

### Where Interfaces Meet Abstraction.

\<div align="center">

\<img src="[https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=25&duration=2500&pause=900&color=A78BFA&center=true&vCenter=true&width=800&lines=DESIGN.+ABSTRACT.+IMPLEMENT.;Java+Interfaces+%26+Abstract+Classes;One+Contract.+Multiple+Implementations.;Turning+OOP+Concepts+Into+Real+Systems](https://readme-typing-svg.demolab.com?font=Orbitron\&weight=700\&size=25\&duration=2500\&pause=900\&color=A78BFA\&center=true\&vCenter=true\&width=800\&lines=DESIGN.+ABSTRACT.+IMPLEMENT.;Java+Interfaces+%26+Abstract+Classes;One+Contract.+Multiple+Implementations.;Turning+OOP+Concepts+Into+Real+Systems)" alt="Animated introduction" />

\<br/>

\<img src="[https://img.shields.io/badge/LANGUAGE-JAVA-orange?style=for-the-badge&logo=openjdk&logoColor=white](https://img.shields.io/badge/LANGUAGE-JAVA-orange?style=for-the-badge\&logo=openjdk\&logoColor=white)" alt="Java"/>
\<img src="[https://img.shields.io/badge/CONCEPT-INTERFACES-8B5CF6?style=for-the-badge](https://img.shields.io/badge/CONCEPT-INTERFACES-8B5CF6?style=for-the-badge)" alt="Interfaces"/>
\<img src="[https://img.shields.io/badge/CONCEPT-ABSTRACTION-06B6D4?style=for-the-badge](https://img.shields.io/badge/CONCEPT-ABSTRACTION-06B6D4?style=for-the-badge)" alt="Abstraction"/>
\<img src="[https://img.shields.io/badge/LEVEL-BEGINNER%20%2F%20INTERMEDIATE-22C55E?style=for-the-badge](https://img.shields.io/badge/LEVEL-BEGINNER%20%2F%20INTERMEDIATE-22C55E?style=for-the-badge)" alt="Level"/>

\</div>

---

## ◈ 01 — THE CONCEPT

**POLYMORPHIX** explores two essential object-oriented programming concepts: **Interfaces and Abstract Classes**.

Through four practical Java applications, this repository demonstrates how common structures can support different implementations.

> One common contract. Different implementations. Structured object-oriented design.

## ◈ 02 — SYSTEM MODULES

| Module                   | OOP Concept    | Implementation              |
| ------------------------ | -------------- | --------------------------- |
| Shape Area Calculator    | Interface      | Square, Circle, Rectangle   |
| Bank Account System      | Interface      | Savings, Current            |
| Shape Calculation System | Abstract Class | Circle, Rectangle, Triangle |
| Library Management       | Abstract Class | Book, Magazine, DVD         |

---

## ◈ 03 — INTERFACE: SHAPE AREA CALCULATOR

The `Shape` interface defines a common `calculateArea()` method. Each implementing class calculates its area differently.

### Class diagram

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +calculateArea() double
    }
    class Square {
        -side double
        +calculateArea() double
    }
    class Circle {
        -radius double
        +calculateArea() double
    }
    class Rectangle {
        -length double
        -breadth double
        +calculateArea() double
    }
    Shape <|.. Square
    Shape <|.. Circle
    Shape <|.. Rectangle
```

### Area calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Create Shape Interface]
    B --> C[Choose Shape]
    C --> D{Shape Type}
    D -->|Square| E[Side x Side]
    D -->|Circle| F[Pi x Radius x Radius]
    D -->|Rectangle| G[Length x Breadth]
    E --> H[Display Area]
    F --> H
    G --> H
    H --> I([END])
```

---

## ◈ 04 — INTERFACE: BANK ACCOUNT SYSTEM

The `BankAccount` interface defines three common operations:

- `deposit()`
- `withdraw()`
- `displayBalance()`

`SavingsAccount` and `CurrentAccount` implement these operations with their own balance rules.

### Class diagram

```mermaid
classDiagram
    class BankAccount {
        <<interface>>
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }
    class SavingsAccount {
        -balance double
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }
    class CurrentAccount {
        -balance double
        -overdraftLimit double
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }
    BankAccount <|.. SavingsAccount
    BankAccount <|.. CurrentAccount
```

### Banking transaction flow

```mermaid
flowchart TD
    A([START]) --> B[Select Account]
    B --> C[Choose Transaction]
    C --> D{Transaction}
    D -->|Deposit| E[Enter Deposit Amount]
    D -->|Withdraw| F[Enter Withdrawal Amount]
    E --> G[Update Balance]
    F --> H{Withdrawal Allowed?}
    H -->|Yes| I[Deduct Amount]
    H -->|No| J[Display Insufficient Balance]
    G --> K[Display Balance]
    I --> K
    J --> K
    K --> L([END])
```

---

## ◈ 05 — ABSTRACT CLASS: SHAPE CALCULATOR

An abstract `Shape` class provides a common structure and requires subclasses to implement:

- `calculateArea()`
- `displayShape()`

### Class diagram

```mermaid
classDiagram
    class Shape {
        <<abstract>>
        +calculateArea()*
        +displayShape()*
    }
    class Circle {
        -radius double
        +calculateArea()
        +displayShape()
    }
    class Rectangle {
        -length double
        -breadth double
        +calculateArea()
        +displayShape()
    }
    class Triangle {
        -base double
        -height double
        +calculateArea()
        +displayShape()
    }
    Shape <|-- Circle
    Shape <|-- Rectangle
    Shape <|-- Triangle
```

### Shape calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Abstract Shape Class]
    B --> C[Select Subclass]
    C --> D{Shape}
    D -->|Circle| E[Pi x Radius x Radius]
    D -->|Rectangle| F[Length x Breadth]
    D -->|Triangle| G[Half x Base x Height]
    E --> H[Display Shape and Area]
    F --> H
    G --> H
    H --> I([END])
```

---

## ◈ 06 — ABSTRACT CLASS: LIBRARY MANAGEMENT

The abstract `LibraryItem` class provides two abstract methods:

- `calculateFine(int daysLate)`
- `displayItem()`

Three subclasses implement these methods: `Book`, `Magazine` and `DVD`.

### Class diagram

```mermaid
classDiagram
    class LibraryItem {
        <<abstract>>
        +calculateFine(daysLate)*
        +displayItem()*
    }
    class Book {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }
    class Magazine {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }
    class DVD {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }
    LibraryItem <|-- Book
    LibraryItem <|-- Magazine
    LibraryItem <|-- DVD
```

### Library fine calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Create Library Item]
    B --> C[Choose Item Type]
    C --> D{Item Type}
    D -->|Book| E[Days Late x 2]
    D -->|Magazine| F[Days Late x 1]
    D -->|DVD| G[Days Late x 5]
    E --> H[Display Item Details]
    F --> H
    G --> H
    H --> I[Display Fine]
    I --> J([END])
```

*Fine rates are illustrative values used for programming practice.*

---

## ◈ 07 — PROJECT STRUCTURE

```text
POLYMORPHIX/
│
├── 01_Interface_Shape/
│   └── ShapeAreaDemo.java
│
├── 02_Interface_Bank_Account/
│   └── BankAccountDemo.java
│
├── 03_Abstract_Shape/
│   └── AbstractShapeDemo.java
│
├── 04_Abstract_Library_Management/
│   └── LibraryManagementDemo.java
│
└── README.md
```

---

## ◈ 08 — OOP CONCEPTS EXPLORED

| Concept              | Application                        |
| -------------------- | ---------------------------------- |
| Interface            | Common method contracts            |
| `implements`         | Interface implementation           |
| Abstract Class       | Common structure                   |
| Inheritance          | Extending parent classes           |
| Method Overriding    | Subclass-specific behaviour        |
| Runtime Polymorphism | Parent references to child objects |
| Encapsulation        | Private data members               |

---

## ◈ 09 — EXECUTION

Make sure Java JDK is installed.

Example:

```bash
javac ShapeAreaDemo.java
java ShapeAreaDemo
```

Run each program from its respective folder using its public class name.

---

## ◈ 10 — TECHNOLOGY STACK

\<div align="center">

\<img src="[https://skillicons.dev/icons?i=java,vscode,git,github](https://skillicons.dev/icons?i=java,vscode,git,github)" alt="Technology stack"/>

\</div>

- **Language:** Java
- **IDE:** Visual Studio Code
- **Concepts:** Interfaces, Abstract Classes, Inheritance, Polymorphism
- **Tools:** JDK, Git, GitHub

---

## ◈ ABOUT THE DEVELOPER

\<div align="center">

### HANSIKA B. M

Computer Science and Engineering Student

Building practical programming foundations through structured problem-solving and object-oriented design.

\<a href="[https://github.com/Hansikamanikandan](https://github.com/Hansikamanikandan)"> \<img src="[https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge\&logo=github)" alt="GitHub profile"/> \</a>

\<br/>\<br/>

\<img src="[https://readme-typing-svg.demolab.com?font=Orbitron&weight=600&size=18&duration=3000&pause=1000&color=06B6D4&center=true&vCenter=true&width=650&lines=ABSTRACTION+REDUCES+COMPLEXITY.;INTERFACES+DEFINE+POSSIBILITIES.;POLYMORPHISM+MULTIPLIES+FLEXIBILITY](https://readme-typing-svg.demolab.com?font=Orbitron\&weight=600\&size=18\&duration=3000\&pause=1000\&color=06B6D4\&center=true\&vCenter=true\&width=650\&lines=ABSTRACTION+REDUCES+COMPLEXITY.;INTERFACES+DEFINE+POSSIBILITIES.;POLYMORPHISM+MULTIPLIES+FLEXIBILITY)" alt="Animated closing message"/>

**POLYMORPHIX — Structure the logic. Simplify the complexity.**

\</div>
