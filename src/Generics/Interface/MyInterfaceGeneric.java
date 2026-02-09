package Generics.Interface;

interface MyInterfaceGeneric <T> {
    public T createInstance(Class<T> ofClass)
        throws IllegalAccessException, InstantiationException;
}
