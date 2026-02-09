import java.util.*;

public class Practise {
    public static void mergeProcedure(int arr[], int l, int r, int mid) {
        int n1 = (mid - l) + 1;
        int n2 = r - mid;
        int lsubarr[] = new int[n1];
        int rsubarr[] = new int[n2];
        int i, j, k = l;
        for (i = 0; i < n1; i++) {
            lsubarr[i] = arr[i + l];
        }
        for (j = 0; j < n2; j++) {
            rsubarr[j] = arr[mid + 1 + j];
        }
        i = 0;
        j = 0;
        while (i < n1 && j < n2) {
            if (lsubarr[i] < rsubarr[j]) {
                arr[k] = lsubarr[i];
                i++;
            } else {
                arr[k] = rsubarr[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = lsubarr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rsubarr[j];
            j++;
            k++;
        }
    }

    public static void mergeSort(int arr[], int l, int r) {
        if (l < r) {
            int mid = l + (r - l) / 2;

            mergeSort(arr, l, mid);

            mergeSort(arr, mid + 1, r);

            mergeProcedure(arr, l, r, mid);

        }
    }

    public static int partition(int[] arr, int l,int r){
        int pivot = arr[l];
        int i=l;
        for(int j=i+1;j<=r;j++){
            if(arr[j]<= pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i]=temp;
            }
        }
        int temp = arr[l];
        arr[l]=arr[i];
        arr[i]=temp;

        return i;
    }

    public static void quickSort(int arr[],int l,int r){
        if(l<r){
            int p = partition(arr,l,r);
            quickSort(arr, l, p-1);
            quickSort(arr,p+1,r);
        }
    }

    public static void main(String[] args) {
        // 0 1 2 3 4 5 6 7 8 9
        int[] arr = { 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        int n = arr.length;
        // mergeSort(arr, 0, n - 1);
         quickSort(arr, 0, n - 1);
        System.out.println(Arrays.toString(arr));

        System.out.println((int)Math.random() );
    }
}
