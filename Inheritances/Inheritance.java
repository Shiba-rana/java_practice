package Inheritances;

class Dog {
    void bark() {
        System.out.println("Inheritances.Dog Bark!");
    }
}

class Lion extends Dog {
    void roar() {
        System.out.println("Inheritances.Lion Roar!");
    }
}

class Animal extends Lion{

    void sound() {
        System.out.println("Inheritances.Animal Makes Sound");
    }
}
/**
 * Inheritances.Inheritance
 */
public class Inheritance {
    public static void main(String[] args) {
        
        Animal a = new Animal();

        a.bark();
        a.roar();
    }
    
}
