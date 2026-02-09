public class InversionCount {
    public static int mergeProcedure(int arr[],int l,int h,int mid){
        int n1=mid-l+1;
        int n2=h-mid;
        int lsubarr[]=new int[n1];
        int rsubarr[]=new int[n2];
        int j,i,k=l;
        for(i=0;i<n1;i++){
            lsubarr[i]=arr[l+i];
        }
        for(j=0;j<n2;j++){
            rsubarr[j]=arr[mid+1+j];
        }
        i=0;j=0;
        int swap=0;
        while((i<n1)&&(j<n2)){
            if(lsubarr[i]<=rsubarr[j]){
                arr[k++]=lsubarr[i++];
            }else{
                arr[k++]=rsubarr[j++];
                swap+=n1-i;
            }
        }

        while(i<n1){
             arr[k++]=lsubarr[i++];
        }
        while(j<n2){
            arr[k++] = rsubarr[j++];
        }

        return swap;

    }
    public static int inversionCount(int arr[],int l,int h){
        int count = 0;
        if(l<h){
            int mid=l+(h-l)/2;
            count+=inversionCount(arr, l, mid);
            count+=inversionCount(arr,mid+1,h);
            count+=mergeProcedure(arr,l,h,mid);
            
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        int count = inversionCount(arr,0,arr.length-1);
        System.out.println(count);
    }
}
