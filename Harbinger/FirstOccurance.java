public class FirstOccurance {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 7, 7, 9, 12, 14 };
        int key = 7;
        int lb = 0;
        int ub = arr.length - 1;
        int mid = 0;
        int ans = 0;

        while (lb <= ub) {
            mid = lb + (ub - lb) / 2;
            if (arr[mid] == key) {
                ans = mid;
                ub = mid - 1;
            } else if (arr[mid] < key) {
                lb = mid + 1;
            } else {
                ub = mid - 1;
            }
        }

        System.out.println(ans);
    }
}