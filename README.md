# Assignment 2: Vehicle Management System

**Author:** Yerlan Sakipkereyev
**Language:** Java

## A. Project Overview

This is a small console program that models different types of vehicles and their drivers. The main idea is to show how inheritance, abstraction and composition/aggregation work in Java.

- **Abstraction** – `Vehicle` is an abstract class. It can't be created with `new`, it only describes what every vehicle has (brand, year, driver) and what every vehicle must be able to do (`startEngine()`, `stopEngine()`).
- **Inheritance** – `Car`, `Motorcycle` and `Truck` extend `Vehicle`. `ElectricCar` extends `Car`, so it inherits from `Vehicle` indirectly (multi-level inheritance).
- **Composition** – every `Vehicle` has a `Driver` field.
- **Aggregation** – one `Driver` object can be assigned to several vehicles. The driver exists separately from the vehicles, so if a vehicle is removed the driver still exists.
- **Polymorphism** – all vehicles are stored in one `Vehicle[]` array, and in a loop each object runs its own version of the overridden methods.

## B. Class Hierarchy

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Car <|-- ElectricCar
    Vehicle o-- Driver

    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Driver driver
        +startEngine()*
        +stopEngine()*
        +displayInfo()
        +setDriver(Driver)
        +displayDriver()
    }
    class Car {
        -int doors
        -String fuelType
    }
    class ElectricCar {
        -int batteryCapacity
    }
    class Motorcycle {
        -boolean hasSidecar
    }
    class Truck {
        -double capacity
        -int numAxles
    }
    class Driver {
        -String name
        -String licenseNumber
        ~int vehicleCount
        +displayDriverInfo()
    }
```

### Superclass: Vehicle

- Fields: `brand`, `year` (protected), `driver` (private).
- Constructor `Vehicle(String brand, int year)`.
- Abstract methods: `startEngine()`, `stopEngine()` – every subclass must implement them.
- Concrete methods: `displayInfo()` prints brand and year, `setDriver()` assigns a driver, `displayDriver()` prints driver info or `No driver assigned` if the driver is `null`.

### Subclasses

| Class | Extends | Extra fields | Constructor |
|-------|---------|--------------|-------------|
| `Car` | `Vehicle` | `doors`, `fuelType` | `super(brand, year)` |
| `Motorcycle` | `Vehicle` | `hasSidecar` | `super(brand, year)` |
| `Truck` | `Vehicle` | `capacity`, `numAxles` | `super(brand, year)` |
| `ElectricCar` | `Car` | `batteryCapacity` | `super(brand, year, doors, "Electric")` |

`ElectricCar` calls the `Car` constructor, and `Car` calls the `Vehicle` constructor, so the constructor chain is `ElectricCar → Car → Vehicle`.

### Overridden methods

- `startEngine()` and `stopEngine()` – each class prints its own message (a truck starts a diesel engine, an electric car turns on its motor silently, etc.).
- `displayInfo()` – each subclass first calls `super.displayInfo()` to print brand and year, then adds its own fields. `ElectricCar` calls `Car`'s version, so it prints doors and fuel and then the battery.

### Driver

- Fields: `name`, `licenseNumber` (private), `vehicleCount` (default access).
- Method `displayDriverInfo()` prints the name, license number and how many vehicles the driver has.

### Access modifiers

| Modifier | Where | Why |
|----------|-------|-----|
| `private` | `driver` in `Vehicle`, all subclass fields, `name` and `licenseNumber` in `Driver` | Data hiding – they can be read only through getters |
| `protected` | `brand`, `year` in `Vehicle` | Subclasses use `brand` directly in their `startEngine()`/`stopEngine()` messages |
| default (no modifier) | `vehicleCount` in `Driver` | `Vehicle` is in the same package and increases it in `setDriver()`, but classes from other packages can't change it |
| `public` | classes, constructors, methods | Used from `Main` |

## C. Instructions to Compile and Run

Requirements: JDK 8 or newer.

```bash
git clone https://github.com/ErlanSakip/assignment2-vehicle-system.git
cd assignment2-vehicle-system/src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output.svg)

What the output shows:

- The `Vehicle[]` array holds four different types (`Car`, `ElectricCar`, `Motorcycle`, `Truck`) and the loop calls `startEngine()`, `displayInfo()`, `stopEngine()` for each of them without errors.
- Each type prints its own engine messages, which shows that overriding works.
- `ElectricCar` prints the info from `Vehicle`, `Car` and itself, which shows the constructor chain and multi-level inheritance.
- Driver Yerlan is assigned to two cars (aggregation, `Vehicles: 2`), and the truck has no driver, so the program prints `No driver assigned` instead of crashing on `null`.

## E. Reflection

Inheritance made the design much shorter. The brand, year, driver and `displayInfo()` are written only once in `Vehicle`, and every subclass gets them automatically, so `Car`, `Motorcycle` and `Truck` only contain what is different about them. Making `Vehicle` abstract was useful because a "vehicle in general" doesn't really have an engine behaviour, but it forces every subclass to write `startEngine()` and `stopEngine()`. Method overriding let each vehicle behave in its own way while `Main` treats them all the same – one loop over a `Vehicle[]` array works for all types, and I could add `ElectricCar` without changing the loop at all.

The hardest part was choosing access modifiers. At first I wanted to make `brand` and `year` private, but then subclasses couldn't use `brand` in their messages without calling a getter every time, so I made them `protected`. The downside is that `protected` fields are also visible to other classes in the same package, so they are less hidden than private ones. With default access I had a similar question for `vehicleCount` in `Driver`: it had to be changed from `Vehicle`, but I didn't want a public setter that anyone could call with any number, so I left it package-private. I also had to remember that a vehicle can exist without a driver, so `displayDriver()` checks for `null` first.
