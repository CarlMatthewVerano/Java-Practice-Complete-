package Generics.Interface;

public class MyInterfaceImpl<T> implements MyInterfaceGeneric<T> {
    @Override
    public T createInstance(Class<T> ofClass) throws IllegalAccessException, InstantiationException {
        return ofClass.newInstance();
    }
}
