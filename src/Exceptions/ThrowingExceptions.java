package Exceptions;

public class ThrowingExceptions {
    public static int divide(int numberToDivide, int numberToDivideBy)
            throws BadNumberException {
        if(numberToDivideBy == 0){
            throw new BadNumberException("Cannot divide by 0");
        }
        return numberToDivide / numberToDivideBy;
    }

    public void callDivide() throws BadNumberException {
            int result = divide(2,0);
            System.out.println(result);
    }
}
