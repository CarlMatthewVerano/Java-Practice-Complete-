package JavaLang.DiffPkgInterfaceTest;

public class ClassB implements MaskTest {
    public void doSomething() {
        System.out.println("Doing something");
    }
    @Override
    public void maskedMethod() {

    }
}
