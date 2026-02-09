package Exceptions.ExecutionContext;

import Exceptions.ExecutionContext.ExecutionContext;

import java.util.List;

public class ExecutionContextExample {


    public static void main(String[] args) {

        ExecutionContext.log("ExecutionContextExample", "main", null);

        try {
            level1();
        } catch(AppException e){
            log(e);
            log(ExecutionContext.getExecutionContext());
        }

    }

    private static void level1() throws AppException {
        ExecutionContext.log("ExecutionContextExample", "level1", null);
        level2();
    }

    private static void level2() throws AppException{
        try {

            ExecutionContext.log("ExecutionContextExample", "level2-1", null);
            level3();
            ExecutionContext.log("ExecutionContextExample", "level2-2", null);

        } catch (Throwable t){

            AppException appException = new AppException();
            ErrorInfo errorInfo = appException.addInfo();
            errorInfo.setCause(t);

            //... fill more data into ErrorInfo object.

            ExecutionContext.log("ExecutionContextExample", "level-2-error",
                    errorInfo);

            throw appException;

        }
    }

    private static void level3() throws Exception {
        ExecutionContext.log("ExecutionContextExample", "main", null);
    }

    private static void log(List<ExecutionContext> executionContext) {
        //log execution context list to file. Perhaps as an XML structure.
    }

    private static void log(AppException e) {
        //log AppException to file. Perhaps as an XML structure.
    }


}
