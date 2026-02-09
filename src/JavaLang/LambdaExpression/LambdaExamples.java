package JavaLang.LambdaExpression;

import java.util.Comparator;

public class LambdaExamples {

    public static void main (String[] args) {
        Comparator<String> stringComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        };

        int comparison = stringComparator.compare("apple", "canana");
        System.out.println("Comparison result: " + comparison);

        Comparator<String> stringComparatorLambda = (String o1, String o2) -> {return o1.compareTo(o2);};

        int comparisonLambda = stringComparatorLambda.compare("apple", "canana");
        System.out.println("Lambda result: " + comparisonLambda);
    }

}
