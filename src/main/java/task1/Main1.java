package task1;

public class Main1 {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};


        MyPredicate<Integer> countJuft = num -> num %2==0;
        MyPredicate<Integer> countToq = num -> num %2!=0;

        int i = countJuftToq(arr, countJuft);
        System.out.println(i);


    }
    public static int countJuftToq(int[] arr, MyPredicate<Integer> predicate) {
        int sum = 0;

        for (int i : arr) {
            if (predicate.test(i)) {
                sum++;
            }
        }
        return sum;
    }

}
