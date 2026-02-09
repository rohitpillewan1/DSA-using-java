public class BinarySearchIn2dMatrix {

    public static boolean binarySearch(int arr[][], int target, int lb, int ub) {
        int m = arr[0].length;
        if (lb <= ub) {
            int mid = (lb + ub) / 2;
            if (arr[mid / m][mid % m] == target) {
                return true;
            } else if (arr[mid / m][mid % m] < target) { // mid kadycha formula ahe mid / no.of columns
                return binarySearch(arr, target, mid + 1, ub);
            } else {
                return binarySearch(arr, target, lb, mid - 1);
            }
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
                { 1, 3, 5, 7 },
                { 10, 11, 16, 20 },
                { 23, 30, 34, 60 }
        };
        int target = 3;
        int lb = 0;
        int ub = arr.length * arr[0].length - 1; // ha formula virtual array chi length kadhay sathi ahe i.e 1D Array

        boolean s = binarySearch(arr, target, lb, ub);
        System.out.println(s);
    }
}
