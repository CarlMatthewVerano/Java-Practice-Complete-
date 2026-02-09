package Generics.Interface;

import Generics.Car;
import Generics.Truck;

public class Example {
    public static void main(String[] args) {
        MyInterfaceImpl<Car> myInterface = new MyInterfaceImpl<>();
        MyInterfaceImpl<Truck> myInterfaceTruck = new MyInterfaceImpl<>();

        try{
            Car car = myInterface.createInstance(Car.class);
            Truck truck = myInterfaceTruck.createInstance(Truck.class);
        } catch (IllegalAccessException | InstantiationException e) {
            throw new RuntimeException(e);
        }
    }
}
