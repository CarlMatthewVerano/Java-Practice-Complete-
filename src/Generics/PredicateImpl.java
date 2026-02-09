package Generics;

import java.util.function.Predicate;

public class PredicateImpl implements Predicate<Object> {
    @Override
    public boolean test(Object t) {
        return false;
    }
}
