package ArrayDataStructure;

public class OneDArrayPrefixSum {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        for(int i=1;i<arr.length;i++) {
            arr[i]=arr[i]+arr[i-1];
        }

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
