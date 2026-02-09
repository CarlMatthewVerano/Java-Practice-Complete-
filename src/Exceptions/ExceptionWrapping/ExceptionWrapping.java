package Exceptions.ExceptionWrapping;

import java.sql.SQLException;

public class ExceptionWrapping {
    public static void main(String[] args) {

    }

    public void action() throws CustomException2, CustomException1 {
        try{
            System.out.println("HELLO");
            throw new CustomException2("error text");
        } catch (CustomException2 customException2) {
            throw new CustomException1("error text", customException2);
        }
    }

    public void test(){
        try{
            throw new CustomException2("error text");
            } catch (CustomException2 customException2) {
            System.out.println();
        }
    }
}
