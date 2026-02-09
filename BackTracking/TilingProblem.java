import java.util.Scanner;

public class TilingProblem {

    public static int tilingProblem(int n) {
        if (n <= 3) {
            return n;
        }
        return tilingProblem(n - 1) + tilingProblem(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = tilingProblem(n);
        System.out.println(ans);
    }
}