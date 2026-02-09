package JavaLang.exercises.java;

public class Exercise5 {
    public static void main(String[] args) {
        DataObject[] dataObjects = new DataObject[5];
        int min = 1;
        int max = 10;
        int range = max - min + 1;
        for (int i = 0; i < dataObjects.length; i++) {
            if (i <= 2){
                dataObjects[i] = new DataObject((int)(Math.random() * range + min), "saturday");
            } else
                dataObjects[i] = new DataObject((int)(Math.random() * range + min), "friday");
        }

        int sum = 0;

        for (DataObject dataObject : dataObjects) {
            if (dataObject.code.equals("friday")){
                sum = sum + dataObject.count;
            }
        }
        System.out.println(sum);
    }
}
