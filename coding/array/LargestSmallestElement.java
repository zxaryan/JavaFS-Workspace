package coding;

public class LargestSmallestElement {
    public static void main(String[] args) {
        int[] arr = { 34, 11, 15, 56, 44 };
        int largest = arr[0];
        int smallest = arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]>largest) {
                largest = arr[i];
            }
        }
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]<smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("Largest Element is : "+largest+" & Smallest Element is : "+smallest);
    }
}
