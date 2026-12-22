package OtherPrograms;

public class AnonymousInnerClass {
    public void show() {
        System.out.print("Inner Class");
    }

    // Inner class
//    class InnerClass {
//        public void show() {
//            System.out.print("Class InnerClass");
//        }
//    }
}

class DemoClass {
    public static void main(String[] args) {

        AnonymousInnerClass obj = new AnonymousInnerClass() {
            // Anonymous Inner Class
            public void show() {
                System.out.print("Anonymous Inner Class");
            }
        };
        obj.show();
    }
}
