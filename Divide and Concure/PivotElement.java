public class PivotElement{

    public static int binarySearch(int arr[],int l,int h,int key){
        if(h<l)
            return -1;

        int mid=l+(h-l)/2;
        if(arr[mid]==key)return mid;

        if(arr[mid]>key) return binarySearch(arr, l, mid-1, key);
        else
           return binarySearch(arr, mid+1, h, key);
    }

    public static int pivotElement(int arr[],int l,int h){
    if(h<l)
        return -1;
    int mid=l+(h-l)/2;
    if(mid<h && arr[mid]>arr[mid+1])
        return mid;
    if(mid>l && arr[mid]<arr[mid-1])
        return mid;
        if(arr[l]>=arr[mid])
        {
          return  pivotElement(arr, l, mid-1);
        }else{
          return  pivotElement(arr, mid + 1 , h );}
        }
    public static void main(String[] args) {
        int arr[] = {6,7,10,1,2,3}, key = 3;
        int pivot = pivotElement(arr,0,arr.length-1);
        if(arr[pivot]==key)
            System.out.println(arr[pivot]);

        if(pivot==-1)
            System.out.println(binarySearch(arr,0,arr.length-1,key));
        
        if(arr[0]>=key)
            System.out.println(binarySearch(arr,pivot+1,arr.length-1,key));
        else
            System.out.println(binarySearch(arr,0,pivot-1,key));

    }
 
}