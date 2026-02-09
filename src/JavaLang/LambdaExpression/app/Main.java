package JavaLang.LambdaExpression.app;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static char toHexDigit(int digitInDecimal) {
        return
                switch(digitInDecimal){
                    case  0 -> '0';
                    case  1 -> '1';
                    case  2 -> '2';
                    case  3 -> '3';
                    case  4 -> '4';
                    case  5 -> '5';
                    case  6 -> '6';
                    case  7 -> '7';
                    case  8 -> '8';
                    case  9 -> '9';
                    case 10 -> 'A';
                    case 11 -> 'B';
                    case 12 -> 'C';
                    case 13 -> 'D';
                    case 14 -> 'E';
                    case 15 -> 'F';

                    default -> '?';
                };
    }
    static class Vehicle {
        int speed = 50;
    }
    static class Car extends Vehicle {
        int speed = 100;
    }


    public static void main(String[] args) {
//        System.out.println(SizeEnum.LARGE.ordinal());
//        System.out.println(toHexDigit(10));
//        StaticVarMethTest.staticFunction();
//        String myString = "Hey";
//
//        Vehicle v = new Car();
//        System.out.println(v.speed);
        System.out.println(InterfaceEx.hello);
        InterfaceImpl impl = new InterfaceImpl();
        impl.sayHello();
    }
}