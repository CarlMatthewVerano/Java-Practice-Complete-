package JavaLang.exercises.java;

public class Exercise4 {
    public static void main(String[] args) {
        DataObject[] dataObjects = new DataObject[3];
        dataObjects[0] = new DataObject(5);
        dataObjects[1] = new DataObject(7);
        dataObjects[2] = new DataObject(3);

        int sum = 0;

        for (DataObject dataObject : dataObjects) {
            sum = sum + dataObject.count;
        }
        System.out.println(sum);
    }
}
