public class Calculator {
    public static void main(String[] args) {
 
        double num1 = Double.parseDouble(args[0]);
        double num2 = Double.parseDouble(args[2]);
        String operator = args[1];
 
        double result = 0;
 
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operation");
                return;
        }
 
        System.out.println("Result : " + result);
    }
}
 
 