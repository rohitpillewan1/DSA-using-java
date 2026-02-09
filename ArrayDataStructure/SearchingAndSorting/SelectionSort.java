package ArrayDataStructure.SearchingAndSorting;

import java.util.Arrays;
// singel swap are occures is every iteration
// it is much better than bubble sort in terms of swap

public class SelectionSort {

    public static void selectionSort(int arr[]){
        int mid_idx=0;
        for(int i=0;i<arr.length-1;i++){
            mid_idx=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[mid_idx]){
                    mid_idx=j;
                }
            }
            if(i!=mid_idx){
                int temp=arr[i];
                arr[i]=arr[mid_idx];
                arr[mid_idx]=temp;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={10,3,5,1,2,7,8,4,9,6};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
