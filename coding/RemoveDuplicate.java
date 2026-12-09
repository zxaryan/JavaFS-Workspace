package coding;

public class RemoveDuplicate {
    public static int RemoveDuplicateElem(int[] nums) {
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                 i++;
                nums[i] = nums[j];
                
            }

        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 1, 2, 2, 2, 3, 3 };
        int k = RemoveDuplicateElem(nums);

        for (int x = 0; x < k; x++) {
            System.out.print(nums[x] + " ");
        }
        System.out.println("\nUnique elements: " + k);

    }
}
