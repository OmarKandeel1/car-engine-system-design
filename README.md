# Quantum Car

Simple Java project for a car factory system with different engine types.

## Design Patterns Used

### Factory Pattern
Used to create engines and cars without exposing the object creation logic.

- `EngineFactory` creates `GasEngine`, `ElectricEngine`, or `HybridEngine`
- `CarFactory` creates a `Car` with the selected engine type

### Strategy Pattern
Used to make the engine replaceable.

The `Car` depends on the `Engine` interface, so it can work with any engine type:

- Gas Engine
- Electric Engine
- Hybrid Engine

The engine can also be replaced at runtime without changing the `Car` logic.

## SOLID Principles Used

### Single Responsibility Principle
Each class has one main responsibility:

- `Car` handles car operations
- `Engine` classes handle engine behavior
- `EngineFactory` handles engine creation
- `CarFactory` handles car creation

### Open/Closed Principle
The system can be extended by adding a new engine type without changing the main car logic.

### Dependency Inversion Principle
`Car` depends on the `Engine` interface, not concrete engine classes.

## How to Run

Run the `Main` class to test the car operations and engine switching.
