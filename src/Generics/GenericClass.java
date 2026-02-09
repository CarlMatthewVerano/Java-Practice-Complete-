package Generics;

import java.util.List;
import java.util.stream.Stream;

public class GenericClass<E>{

    public <T> void adds(T element, List<T> list){
        list.add(element);
    }

    public <T> T addAndReturn(T element, List<T> list){
        list.add(element);
        return element;
    }
}
