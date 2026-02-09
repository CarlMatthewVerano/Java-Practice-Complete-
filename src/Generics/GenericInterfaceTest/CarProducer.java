package Generics.GenericInterfaceTest;

class CarProducer implements MyProducer<Car>{

    @Override
    public Car produce() {
        return new Car();
    }
}