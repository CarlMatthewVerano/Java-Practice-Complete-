package Generics.GenericInterfaceTest;

class Test {
    MyProducer<Car> myCarProducer = new CarProducer();

    Car produce = myCarProducer.produce();
}
