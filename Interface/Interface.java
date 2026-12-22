package Interface;// Example 1

//interface Payment {
//    void pay();
//}
//
//class UpiPayment implements Payment{
//    public void pay() {
//        System.out.println("Upi Payment!");
//    }
//}
//
///**
// * Interface
// */
//public class Interface {
//    public static void main(String[] args) {
//        UpiPayment p = new UpiPayment();
//
//        p.pay();
//    }
//
//}
//



// Example  2

interface A {
    String name = "Shiba";
    int age = 22;

    void domain();
    void printDetails();
}

class B implements A {
    public void domain() {
        System.out.println("Java Backend Developer");
    }

    public void printDetails() {
        System.out.println("Name: " + A.name + "\nAge: " + A.age);
    }
}

class DemoInterface {
    public static void main(String[] args) {
        A obj;
        obj = new B();
        obj.domain();
        obj.printDetails();
    }
}



