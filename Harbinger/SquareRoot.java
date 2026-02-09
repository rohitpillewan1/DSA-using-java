public class SquareRoot {
    public static void main(String[] args) {
        int n = 20;
        int lb = 0;
        int ub = n - 1;
        int val = 0;
        int mid = 0;
        int ans = 0;
        while (lb <= ub) {
            mid = lb + (ub - lb) / 2;
            val = mid * mid;
            if (val == n) {
                ans = mid;
                break;
            } else if (val < n) {
                lb = mid + 1;
                ans = mid;
            } else {
                ub = mid - 1;
            }
        }
        System.out.println(ans);
    }
}
