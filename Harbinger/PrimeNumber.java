public class PrimeNumber {
    public static void main(String[] args) {
        boolean temp = true;
        for (int i = 2; i <= 100; i++) {
            temp=true;
            for (int j = 2; j < i; j++) {
                if (i%j == 0) {
                    temp = false;
                    break;
                }
            }
            if (temp) {
                System.out.print(i+" ");
            }
        }

    }
}
