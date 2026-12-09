package coding;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = { 34, 11, 15, 56,44, 56, 44 };
        int largest = arr[0];
        int secondLargest = -1;
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest&&arr[i]!=largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);
    }
}
