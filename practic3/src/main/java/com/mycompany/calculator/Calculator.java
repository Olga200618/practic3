public class Calculator {

    /**
     * @param a 
     * @param b
     * @return
     * @throws InvalidInputException
     */
    public double add(double a, double b) throws InvalidInputException {
        if (a < 0 || b < 0) {
            throw new InvalidInputException("Додавання: Вхідні дані не можуть бути від'ємними.");
        }
        return a + b;
    }

    /**
     * @param a 
     * @param b 
     * @return
     * @throws InvalidInputException
     */
    public double subtract(double a, double b) throws InvalidInputException {
        if (a < 0 || b < 0) {
            throw new InvalidInputException("Віднімання: Вхідні дані не можуть бути від'ємними.");
        }
        return a - b;
    }

    /**
     * @param a 
     * @param b 
     * @return 
     * @throws InvalidInputException 
     */
    public double multiply(double a, double b) throws InvalidInputException {
        if (a < 0 || b < 0) {
            throw new InvalidInputException("Множення: Вхідні дані не можуть бути від'ємними.");
        }
        return a * b;
    }

    /**
     * @param a 
     * @param b
     * @return 
     * @throws ArithmeticException 
     * @throws InvalidInputException 
     */
    
    public double divide(double a, double b) throws ArithmeticException, InvalidInputException {
        if (a < 0 || b < 0) {
            throw new InvalidInputException("Ділення: Вхідні дані не можуть бути від'ємними.");
        }
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе.");
        }
        return a / b;
    }
    
    public double sqrt(double a) throws InvalidInputException {
        if (a < 0) {
            throw new InvalidInputException("Квадратний корінь: Число не може бути від'ємним.");
        }
        return Math.sqrt(a);
    }
}