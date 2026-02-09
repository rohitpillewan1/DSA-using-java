import java.util.*;

public class s {

    static class pair {
        int min;
        int max;
    }

    public static pair minMaxElement(int arr[], int l, int r) {
        pair minMax = new pair();
        pair minMaxLeft = new pair();
        pair minMaxRight = new pair();

        if (l == r) {
            minMax.max = arr[l];
            minMax.min = arr[l];
            return minMax;
        }
        if (l == r - 1) {
            minMax.max = Math.max(arr[l], arr[r]);
            minMax.min = Math.min(arr[l], arr[r]);
            return minMax;
        } else {
            int mid = l + (r - l) / 2;
            minMaxLeft = minMaxElement(arr, l, mid);
            minMaxRight = minMaxElement(arr, mid + 1, r);

            minMax.max = Math.max(minMaxLeft.max, minMaxRight.max);
            minMax.min = Math.min(minMaxLeft.min, minMaxRight.min);
        }
        return minMax;
    }

    public static void main(String[] args) {
        int arr[] = { 5, 4, 3, 2, 1 };
        pair p = minMaxElement(arr, 0, arr.length - 1);
        System.out.println(p.max);
        System.out.println(p.min);
    }
}