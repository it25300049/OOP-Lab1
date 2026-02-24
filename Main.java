package Q5;
public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

// Expression 1: (3 * 4 + 5 * 7)^2
        int expr1 = calculator.square(
                calculator.add(calculator.multiply(3, 4),calculator.multiply(5, 7))
        );

// Expression 2: (4 + 7)^2 + (8 + 3)^2
        int expr2 = calculator.add(
                calculator.square(calculator.add(4, 7)),calculator.square(calculator.add(8, 3))
        );

        System.out.println("Result of Expression 1: " + expr1);
        System.out.println("Result of Expression 2: " + expr2);
    }
}