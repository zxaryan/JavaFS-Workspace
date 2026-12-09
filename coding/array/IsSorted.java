package coding;

public class IsSorted {
    public static void main(String[] args) {
        int[] arr = { 3, 6, 7, 7,4, 7, 8 };
        boolean isSorted = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
               isSorted = false;
               break;
            }
        }
        System.out.println("Is sorted : "+ isSorted);
    }
}
