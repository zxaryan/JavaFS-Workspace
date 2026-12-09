package coding;

import java.util.Arrays;

/**
 * ReverseArray
 */
public class ReverseArray {

    public static void main(String[] args) {
        int[] arr = { 4, 1, 5, 6, 4 };
        // List<Integer> rev = new LinkedList<>();
        // for (int i = arr.length-1; i >= 0; i--) {
        // rev.add(arr[i]);
        // }
        // System.out.println(rev);
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            left = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }
}