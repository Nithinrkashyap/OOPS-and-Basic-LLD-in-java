package Polymorphism;

//Inheritence is a IS-A relationship
// Parent class
class Vehicle {
    void start() {
      System.out.println("Starting a generic vehicle");
    }
  }
  
  // Subclasses overriding the start method
  class Car extends Vehicle {
    @Override
    void start() {
      System.out.println("Starting a car");
    }
  }
  
  class Bike extends Vehicle {
    @Override
    void start() {
      System.out.println("Starting a bike");
    }
  }
  
  class Truck extends Vehicle {
    @Override
    void start() {
      System.out.println("Starting a truck");
    }
  }


public class main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Bike(), new Truck()};
        for(var vehicle : vehicles){
            vehicle.start();
        }
    }
    

}
