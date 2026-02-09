public class BinarySearchUsingRecursion {

    public static int binarySearch(int arr[], int target, int lb, int ub) {
        if (lb <= ub) {
            int mid = lb + (ub - lb) / 2;
            if (target == arr[mid]) {
                return mid;
            } else if (arr[mid] < target) {
                return binarySearch(arr, target, mid + 1, ub);
            } else {
                return binarySearch(arr, target, lb, mid - 1);
            }
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 9, 10, 13, 15 };
        int target = 21;
        int lb = 0;
        int ub = arr.length - 1;
        int ans = binarySearch(arr, target, lb, ub);
        System.out.println(ans);

    }
}
