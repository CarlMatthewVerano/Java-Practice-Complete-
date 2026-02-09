package Exceptions.Resource;

import java.io.IOException;
import java.sql.SQLException;

public class TryWithResourcesExample {
    public static void main(String[] args) throws Exception {
        try{
            workOnResources();
        } catch(SQLException | IOException e) {
            System.out.println();
        } catch (Exception e){}
    }

    public static void workOnResources() throws Exception {
        try (AutoClosableResource resource = new AutoClosableResource("One", true);
             AutoClosableResource resource2 = new AutoClosableResource("Two", true)
        ) {
            // use resource
            resource.doOp(true);
            resource2.doOp(false);
        } catch (Exception e) {
            e.printStackTrace();
            Throwable[] suppressed = e.getSuppressed();
            System.out.println(suppressed);
        }
//        finally {
//            System.out.println("Finally block executed");
//            throw new Exception("Exception from finally block");
//        }
    }
}


