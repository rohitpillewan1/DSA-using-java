import java.util.*;

public class FindTheSubArrayWithGivenSumK {
    public static int[] findSubArray(int arr[], int sum) {
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
        int currentSum = 0;
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            // if (currentSum - sum == 0) {
            //     return new int[] { 0, i };
            // }

            if (map.containsKey(currentSum - sum)) {
                // return new int[] { map.get(currentSum - sum) + 1, i };
               count++;
            }
             if (currentSum - sum == 0) {
                // return new int[] { 0, i };
                count++;
            }
            map.put(currentSum, i);
        }
        System.out.println(count);
        return new int[] { 0, 0 };

    }

    public static void main(String[] args) {
        int arr[] = { 0,0,0,0,0,0,0,0,0,0 };
        int sum = 0;
        int arr2[] = findSubArray(arr, sum);
        System.out.println(Arrays.toString(arr2));
    }
}
