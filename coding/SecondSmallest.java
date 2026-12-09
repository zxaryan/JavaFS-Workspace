package coding;

public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr = {43, 12, 15,58,33,15,99, 33};
        int smallest = arr[0];
        int secondSmallest = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<smallest) {
                secondSmallest = smallest;
                smallest=arr[i];
            }
            else if (arr[i]<secondSmallest && arr[i]!=smallest) {
                secondSmallest = arr[i];
            }
        }
        System.out.println(secondSmallest);
    }
}
