package JavaLang.exercises.java;

import java.util.HashMap;

public class Exercise6 {
    public static void main(String[] args) {
        HashMap<String, Integer> sumsForCodes = new HashMap<>();

        DataObject[] dataObjects = new DataObject[5];

        dataObjects[0] = new DataObject(1, "saturday");
        dataObjects[1] = new DataObject(1, "saturday");
        dataObjects[2] = new DataObject(2, "friday");
        dataObjects[3] = new DataObject(3, "friday");
        dataObjects[4] = new DataObject(5, "saturday");

        int sum = 0;
        for (DataObject dataObject : dataObjects) {
            sumsForCodes.putIfAbsent(dataObject.code, 0);
            sum = sumsForCodes.get(dataObject.code);
            sum += dataObject.count;
            sumsForCodes.put(dataObject.code, sum);
        }
        System.out.println(sumsForCodes);
    }
}
