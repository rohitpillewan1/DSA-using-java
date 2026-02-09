public class KadensAlgorithm {
    public static void main(String[] args) {
        int arr[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int sum = 0;
        int maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (maxValue < sum) {
                maxValue = sum;
            }
            if (sum < 0) {
                sum = 0;
            }

        }
        System.out.println(maxValue);
    }
}
