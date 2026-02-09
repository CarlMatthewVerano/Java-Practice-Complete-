package Exceptions;

public class NestedExceptions {
    public static void main(String[] args) throws BadNumberException {
        ThrowingExceptions te = new ThrowingExceptions();
        te.callDivide();
    }
}
