package task2;


import java.util.function.Predicate;

public class Main2 {
    public static void main(String[] args) {

        MyToIntFunction<String> parseToIntLambda = (String str) -> {
            return Integer.parseInt(str);
        };

        MyToIntFunction<String> parseToIntMR = Integer::parseInt;

        int i = parseToIntMR.applyAsInt("1234");
        int ii = parseToIntLambda.applyAsInt("1234");

        System.out.println(i);
        System.out.println(ii);

    }
}
