
import java.util.*;

// [2] 
// [2]p
// []
// [1]
// [1]p
// [1, 2]
// [1, 2]p

public class printCombinationOfNumber {

    public static void printSequences(int arr[], int index, ArrayList<Integer> list) {
        if (arr.length == index) {
            
                System.out.println(list+"p");
            
            return;
        }
        printSequences(arr, index + 1, list);
        list.add(arr[index]);
        System.out.println(list+" ");
        printSequences(arr, index +1, list);
        list.remove(list.size() - 1);
        System.out.println(list+" ");
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2 ,3};
        // System.out.println(Arrays.toString(arr));
        printSequences(arr, 0,new ArrayList<Integer>());

    }
}
