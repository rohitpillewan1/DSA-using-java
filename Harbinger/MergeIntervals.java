import java.util.Arrays;

public class MergeIntervals {
    public static void main(String[] args) {
        int arr[][] = new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } };

        int ans[][] = new int[arr.length][2];
        int k = 0;

        // ✔ Fix 1: Add first interval
        ans[k] = new int[]{arr[0][0], arr[0][1]};
        k++;

        for (int i = 1; i < arr.length; i++) {

            int lastStart = ans[k-1][0]; // last merged start
            int lastEnd   = ans[k-1][1]; // last merged end

            // ✔ Fix 2: Correct overlap condition
            if (arr[i][0] <= lastEnd) {
                // ✔ Fix 3: merge using max end
                ans[k-1][1] = Math.max(lastEnd, arr[i][1]);
            } 
            else {
                ans[k] = new int[] { arr[i][0], arr[i][1] };
                k++;
            }
        }

        // print only filled intervals
        for (int i = 0; i < k; i++) {
            System.out.println(Arrays.toString(ans[i]));
        }
    }
}
