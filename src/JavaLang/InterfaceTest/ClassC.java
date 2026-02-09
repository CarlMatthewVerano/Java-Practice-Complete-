package JavaLang.InterfaceTest;

import JavaLang.DiffPkgInterfaceTest.ClassB;

public class ClassC extends ClassB {
    public void callB() {
        ClassB b = new ClassB();
        b.doSomething();
    }
}
