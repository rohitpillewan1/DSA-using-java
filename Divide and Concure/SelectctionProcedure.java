public class SelectctionProcedure {
    public static int partition(int arr[], int l, int r) {
        int pivot = arr[l];
        int i = l;
        for (int j = i + 1; j <= r; j++) {
            if (pivot >= arr[j]) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[i];
        arr[i] = arr[l];
        arr[l] = temp;

        return i;

    }

    public static int selectionProcedure(int arr[], int l, int r, int kthElement) {
        if (l <= r) {
            int p = partition(arr, l, r);
            if (p == kthElement - 1) {
                return arr[kthElement - 1];
            } else if (p > kthElement - 1) {
                return selectionProcedure(arr, l, p - 1, kthElement);
            } else {
                return selectionProcedure(arr, p + 1, r, kthElement);
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 3,2,3,1,2,4,5,5,6 };
        int kth = 4;
        int kthElement = arr.length-kth+1;
        int ans = selectionProcedure(arr, 0, arr.length - 1, kthElement);
        System.out.println(ans);
    }

}
