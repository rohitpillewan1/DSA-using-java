import java.util.Arrays;

public class ZerosOnesSorting {
    public static void main(String[] args) {
        int arr[] = {0,2, 1, 2, 0, 1, 0, 2, 1 };
        int lb = 0;
        int mid = 0;
        int ub = arr.length - 1;
        while (mid <= ub) {
            if (arr[mid] == 0) {
                int temp = arr[mid];
                arr[mid] = arr[lb];
                arr[lb] = temp;
                lb++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[ub];
                arr[ub] = temp;
                ub--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}