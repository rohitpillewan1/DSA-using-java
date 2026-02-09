package ArrayDataStructure;

public class PallindromeArray {
    public static void main(String[] args) {
        int []arr = {1,2,3,2,1};
        int n=arr.length;
        boolean x=true;
        for(int i=0;i<n/2;i++) {
            if(arr[i]!=arr[n-i-1]){
                x=false;
                System.out.println("Not a palindrome");
                break;
            }
        }

        if(x){
            System.out.println("Array is palindrome");
        }
    }
}
