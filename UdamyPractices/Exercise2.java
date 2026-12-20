// Question: Mastering Abstraction in Java: Interfaces and Abstract Classes in Java
//Create a Java program that models real-world machines using abstraction principles.
//
//Your task is to:
//
//Create an interface called Machine with one method:
//
//String start();
//
//
//Create an abstract class called Appliance that:
//
//Implements Machine
//
//Has a String name field
//
//Has a constructor to set the name
//
//Create two concrete classes:
//
//Fan, which extends Appliance and overrides start() to return "Fan is running"
//
//WashingMachine, which extends Appliance and overrides start() to return "Washing Machine is operating"
//
//In the main() method:
//
//Create one object of each type using the interface reference:
//
//Machine fan = new Fan("Fan");
//Machine washer = new WashingMachine("Washing Machine");
//Call start() on each and print the result.


// Answer:
package UdamyPractices;

// TODO: Create an interface called Machine with one method: String start()
interface Machine {
    String start();
}

// TODO: Create an abstract class called Appliance that:
// - Implements Machine interface
abstract class Appliance implements Machine {
    String name;

    public Appliance(String name) {
        this.name = name;
    }
}


// TODO: Create a class Fan that:
// - Extends Appliance
class Fan extends Appliance {
    public Fan(String name) {
        super(name);
    }

    @Override
    public String start() {
        return "Fan is running";
    }
}

// TODO: Create a class WashingMachine that:
// - Extends Appliance
class WashingMachine extends Appliance {
    public WashingMachine(String name) {
        super(name);
    }

    @Override
    public String start() {
        return "Washing Machine is operating";
    }
}

public class Exercise2 {
    public static void main(String[] args) {
        // TODO: Create objects of Fan and WashingMachine using interface references
        // TODO: Print the result of start() for each object
        Machine fan = new Fan("Fan");
        Machine washer = new WashingMachine("Washing Machine");

        System.out.println(fan.start());
        System.out.print(washer.start());
    }
}
