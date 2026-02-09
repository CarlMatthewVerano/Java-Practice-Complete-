package JavaLang.exercises.java;

public class DataObject {
    int count = 0;

    public String code;
    DataObject(int count) {
        this.count = count;
    }

    DataObject(int count, String code){
        this.count = count;
        this.code = code;
    }
}
