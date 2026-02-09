package Generics;

import java.util.ArrayList;
import java.util.List;

public class GenericExample {
    public static void main(String[] args) {
        GenericClass genericClass = new GenericClass();

        List<Car> cars = new ArrayList<>();

        genericClass.adds(new Car(4), cars);
    }
}
