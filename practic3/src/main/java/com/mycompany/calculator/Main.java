import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        double result = 0;
        
        System.out.println("--- Калькулятор з обробкою винятків ---");

        try {
            System.out.print("Введіть перше число (double): ");
            double num1 = scanner.nextDouble();

            System.out.print("Введіть друге число (double): ");
            double num2 = scanner.nextDouble();

            System.out.print("Введіть операцію (+, -, *, /): ");
            String operation = scanner.next();

            switch (operation) {
                case "+":
                    result = calculator.add(num1, num2);
                    System.out.println("Результат додавання: " + result);
                    break;
                case "-":
                    result = calculator.subtract(num1, num2);
                    System.out.println(" Результат віднімання: " + result);
                    break;
                case "*":
                    result = calculator.multiply(num1, num2);
                    System.out.println(" Результат множення: " + result);
                    break;
                case "/":
                    result = calculator.divide(num1, num2);
                    System.out.println(" Результат ділення: " + result);
                    break;
                case "sqrt": 
                    result = calculator.sqrt(num1);
                    System.out.println(" Результат квадратного кореня (від першого числа): " + result);
                    break;
                default:
                    System.err.println(" Невідома операція. Спробуйте ще раз.");
                    return; 
            }

        } catch (ArithmeticException e) {
            System.err.println("\n Виключення ArithmeticException: " + e.getMessage());
            
        } catch (InvalidInputException e) {
            System.err.println("\n Виключення InvalidInputException: " + e.getMessage());

        } catch (InputMismatchException e) {
            System.err.println("\n Виключення InputMismatchException: Невірний формат вхідних даних. Будь ласка, введіть число.");
        
        } catch (Exception e) {
            System.err.println("\n Виникла непередбачена помилка: " + e.getMessage());
        } 
        
        finally {
            System.out.println("\n Завершення обробки запиту.");
            scanner.close();
        }
    }
}