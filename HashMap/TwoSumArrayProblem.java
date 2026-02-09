import java.util.*;
public class TwoSumArrayProblem {

    public static  int[] twoSumArray(int arr[],int target){
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
        int a[]=new int[2];
          a[0]=-1;
          a[1]=-1;
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],i);
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target && map.containsKey(0)==true){
                a[0]=i;
                a[1]=map.get(0);
                break;
            }else{
                if(map.containsKey(target - arr[i])){
                    if(map.get(target - arr[i])>i){
                        arr[0]=i;
                        arr[1]=map.get(target-arr[i]);
                        break;
                    }
                }
               
            }
        }
      
        return a;
    }
    public static void main(String[] args) {
        int arr[]={3,2,4};
        int target = 9;
        int a2[]=twoSumArray(arr,target);
          System.out.println(Arrays.toString(a2));
    }
}
