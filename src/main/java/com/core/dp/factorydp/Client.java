package com.core.dp.factorydp;


public class Client {

    /*
1. What Is Factory Design Pattern?
Factory Design Pattern is a creational pattern that centralizes object creation logic
and returns objects based on input without exposing instantiation details, enabling loose coupling and easy extensibility.

✅ Creation logic is centralized
✅ Client depends on abstraction, not implementation


2. The Problem It Solves (Why We Need It)

public class Client {
    public static void main(String[] args) {

        String vehicleType = "CAR";
        Vehicle vehicle;

        if (vehicleType.equals("CAR")) {
            vehicle = new Car();      // direct object creation
        } else if (vehicleType.equals("BIKE")) {
            vehicle = new Bike();     // direct object creation
        } else {
            throw new IllegalArgumentException("Invalid vehicle type");
        }

        vehicle.start();
    }
}

4. What Is Wrong Here? (Problems)
❌ 1. Tight Coupling
The client knows all concrete classes (Car, Bike).

❌ 2. Violates Open–Closed Principle
If you add a new vehicle:
class Truck implements Vehicle { }

You must modify client code:
else if (vehicleType.equals("TRUCK")) {
  vehicle = new Truck();
  }

❌ 3. Repeated Logic
If vehicle creation is needed in 10 different classes, the same if-else logic will be copied everywhere.

❌ 4. Harder to Maintain & Test
Changes in object creation affect multiple places.


     */


    public static void main(String[] args) {
        Vehicle vehicle = VehicleFactory.getVehicle("CAR");
        vehicle.start();
    }
}

