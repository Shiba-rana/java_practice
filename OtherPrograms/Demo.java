package OtherPrograms;

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }
}

public class Demo {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;

        Calculator cal = new Calculator();
        int sum = cal.add(num1, num2);
        int sub = cal.sub(num1, num2);
        System.out.println(sum);
        System.out.println(sub);
    }
}
