public class MergeSort{
    public static void mergeProcedure(int arr[],int l,int r,int mid){
        int n1 = mid-l+1;
        int n2 = r-mid;
        int i,j,k;

        int lsubarr[] = new int[n1];
        int rsubarr[] = new int[n2];

        for( i=0;i<n1;i++){
            lsubarr[i] = arr[l+i];
        }

        for( i=0;i<n2;i++){
            rsubarr[i]=arr[mid + 1+i];
        }
         i=0;j=0;k=l;
        while(i<n1 && j<n2){
            if (lsubarr[i]<rsubarr[j]){
                arr[k]=lsubarr[i];
                i++; 
            }else{
                arr[k]=rsubarr[j];
                j++;
            }
            k++;
        }
        while(i<n1){
              arr[k]=lsubarr[i];
                i++; 
                k++;
        }
         while(j<n2){
              arr[k]=rsubarr[j];
                j++; 
                k++;
        }
    }
    public static void mergeSort(int arr[],int l,int r){
        if (l<r) {
            // Divide technique
            int mid = l+(r-l)/2; 
            //for left side
            mergeSort(arr, l, mid);

            //for right side
            mergeSort(arr,mid+1 , r );

            //for combining

            mergeProcedure(arr,l,r,mid);


        }
    }

    public static void printArr(int arr[],int n){
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,9,8,7,6,5,4,3,2,1};
        int n = arr.length;

        System.out.println("Array before sort is: ");
        printArr(arr, n);

        mergeSort(arr, 0, n-1);

        System.out.println("Array after sort is: ");
        printArr(arr, n);
    }
}