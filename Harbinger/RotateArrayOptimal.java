import java.util.Arrays;

public class RotateArrayOptimal {
    public static int[] reverseArray(int arr[], int left, int right) {
        while (left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }

    public static void rotate(int[] nums, int k) {
        k = k % nums.length;
        nums = reverseArray(nums, 0, nums.length - 1);
        nums = reverseArray(nums, 0, k - 1);
        nums = reverseArray(nums, k, nums.length - 1);
        System.out.println(Arrays.toString(nums));
    }

    public static void rotateRightLeft(int nums[], int k) {
        k = k % nums.length;
        nums = reverseArray(nums, 0, nums.length - 1);
        nums = reverseArray(nums, 0, nums.length - k - 1);
        nums = reverseArray(nums, nums.length - k, nums.length - 1);
        System.out.println(Arrays.toString(nums));
    }

    public static void main(String[] args) {
        int arr[] = { -1, -100, 3, 99 };
        RotateArrayOptimal.rotate(arr, 2);
        RotateArrayOptimal.rotateRightLeft(arr, 2);
    }

}
