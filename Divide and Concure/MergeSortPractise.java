import java.util.*;
public class MergeSortPractise {

    public static void mergeProcedure(int arr[],int l,int r,int mid){
        int i,j,k;
        int n1=(mid-l)+1;
        int n2=r-mid;

        int lsubarr[] = new int[n1];
        int rsubarr[] = new int[n2];

        for( i=0;i<n1;i++){
            lsubarr[i] = arr[l+i];
        }

        for(j=0;j<n2;j++){
            rsubarr[j] = arr[mid+1+j];
        }
        i=0;j=0;k=l;
        while(i<n1 && j<n2){
            if(lsubarr[i]<rsubarr[j]){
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
        }
    }

    public static void mergeSort(int arr[],int l,int r){
        if(l<r){
            int mid=l+(r-l)/2;

            mergeSort(arr, l, mid);

            mergeSort(arr, mid+1, r);

            mergeProcedure(arr, l, r, mid);

        }
    }
    public static void insertionSort(int arr[]){
        int j;
        for(int i=0;i<arr.length-1;i++){
            j=i+1;
            while(j>0 && arr[j]<arr[j-1]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={10,9,8,7,6,5,4,3,2,1};

        System.out.println("Before Sorting :");
        System.out.println(Arrays.toString(arr));
        mergeSort(arr,0,arr.length-1);
        
        System.out.println("After Sorting :");
        System.out.println(Arrays.toString(arr));

        insertionSort(arr);
          System.out.println(Arrays.toString(arr));
        
    }
}
