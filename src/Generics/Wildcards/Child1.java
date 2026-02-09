package Generics.Wildcards;

public class Child1 extends Parent {
    void something() {
        GenericClass<? super Parent> genericClass = new GenericClass<>();
        genericClass.adds(new Parent());
    }
}
