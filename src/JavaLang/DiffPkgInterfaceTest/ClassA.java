package JavaLang.DiffPkgInterfaceTest;

public class ClassA {
    protected interface iAmProtected {
        void doSomething();
    }
    protected static interface iAmAlsoProtected {
        void doSomethingElse();
    }
    public interface iAmPublic {
        void doAnotherThing();
    }
    public static interface iAmAlsoPublic {
        void doYetAnotherThing();
    }

    public void somethingElse(){
        System.out.println("Doing something else");
    }

    public void maskTest() {
        MaskTest something = new ClassB();
        something.maskedMethod();
    }
}
