public class MinMax {

    static class pair {
        int min;
        int max;
    }

    public static pair getMinMax(int arr[], int l, int r) {
        pair minMax = new pair();
        pair minMaxLeft = new pair();
        pair minMaxRight = new pair();

        if (l == r) {
            if (arr[l] < arr[r]) {
                minMax.min = arr[l];
                minMax.max = arr[r];
            } else {
                minMax.min = arr[r];
                minMax.max = arr[l];
            }
            return minMax;
        } else if (l == r - 1) {
            minMax.min = Math.min(arr[l], arr[r]);
            minMax.max = Math.max(arr[l], arr[r]);
            return minMax;
        } else {
            int mid = l + (r - l) / 2;
            minMaxLeft = getMinMax(arr, l, mid);
            minMaxRight = getMinMax(arr, mid + 1, r);

            minMax.min = Math.min(minMaxLeft.min, minMaxRight.min);
            minMax.max = Math.max(minMaxLeft.max, minMaxRight.max);
        }
        return minMax;
    }

    public static void main(String[] args) {
        int[] arr = { 50, 45, 11, 9, 15, 75, 89, 97 };
        pair minMax = getMinMax(arr, 0, arr.length - 1);
        System.out.println("min :" + minMax.min);
        System.out.println("max :" + minMax.max);
    }
}
