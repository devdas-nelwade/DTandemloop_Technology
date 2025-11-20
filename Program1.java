class Calculator{
    double a;
    double b;

    Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    double calculate(String operation) {
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "sub":
                return a - b;
            case "mul":
                return a * b;
            case "div":
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                    return 0;
                }
                return a / b;
            default:
                System.out.println("Invalid operation");
                return 0;
        }
    }
}

public class Program1 {
    public static void main(String[] args) {
        Calculator c = new Calculator(10, 5);
        System.out.println(c.calculate("add"));
        System.out.println(c.calculate("sub"));
        System.out.println(c.calculate("mul"));
        System.out.println(c.calculate("div"));
    }
}
