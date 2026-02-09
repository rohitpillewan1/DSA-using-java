package ArrayDataStructure;

public class MissingNumberInAnArray {
    public static void main(String[] args) {
        int arr[]={1,2,4,5,6,7};
        // int n=arr.length; 
        // n=(n+1)*(n+2)/2;
        // System.out.println(n); 
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++) {
            max=Math.max(max,arr[i]);
        }
        max=(max*(max+1))/2;
        for(int i=0;i<arr.length;i++){
            max=max-arr[i];
        }
        System.out.println(max);
    }
}
