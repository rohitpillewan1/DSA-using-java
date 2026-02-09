import java.util.Arrays;

public class RotateArray {
    public static void rotate(int[] nums, int k) {
        k = k % nums.length;
        int arr[] = new int[nums.length];
        int m = 0;
        for (int i = nums.length - k; i < nums.length; i++) {
            arr[m] = nums[i];
            m++;
        }
        for (int i = 0; i < nums.length - k; i++) {
            arr[m] = nums[i];
            m++;
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i];
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void main(String[] args) {
        RotateArray.rotate(new int[] { 1, 3, 4, 5, 7, 8 }, 2);
    }

}
