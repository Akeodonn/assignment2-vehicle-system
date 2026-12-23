# Vehicle Management System

## Project Overview
This Java program manages different types of vehicles and their drivers.
- **Inheritance:** Car, Motorcycle and Truck extend Vehicle.
- **Abstraction:** Vehicle is abstract and declares startEngine() and stopEngine().
- **Composition and aggregation:** each Vehicle has a Driver, and one Driver can be linked to several vehicles.

## Class Hierarchy
- Vehicle (abstract superclass): brand, year, displayInfo()
  - Car: doors, fuelType
  - Motorcycle: hasSidecar
  - Truck: capacity, numAxles

Each subclass overrides startEngine() and stopEngine().

### Access Modifiers
- private: subclass fields, Driver fields, the driver reference
- protected: brand and year, so subclasses can use them
- default: showDriver(), visible only inside the same package
- public: classes, constructors and main methods of the system

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.png)

## Reflection
## Reflection
Inheritance made my work easier. I wrote brand and year only once in Vehicle, and Car, Motorcycle and Truck got them automatically. With method overriding, each vehicle starts and stops its engine in its own way.

The hard part for me was access levels. I used protected for brand and year, so the subclasses can use them. A method without a modifier works only inside the same package.