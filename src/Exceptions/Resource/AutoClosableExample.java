package Exceptions.Resource;

public class AutoClosableExample implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("Resource closed");
    }
}
