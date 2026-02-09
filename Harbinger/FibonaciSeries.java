public class FibonaciSeries {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int ans = 0;
        int n = 10;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                System.out.print(a + " ");
                continue;
            }
            if (i == 1) {
                System.out.print(b + " ");
                continue;
            }
            ans = a + b;
            System.out.print(ans + " ");
            a = b;
            b = ans;
        }
    }

}
