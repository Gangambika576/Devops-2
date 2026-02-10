package myapp;

public class App {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Running myapp...");
        System.out.println("Result: " + calc.add(10, 20));
    }
}