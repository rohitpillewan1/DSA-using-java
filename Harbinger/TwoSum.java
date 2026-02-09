import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        int nums[] = { 3, 2, 4 };
        int target = 6;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int ans = target - nums[i];
            if (map.containsKey(ans)) {
                System.out.println(map.get(ans) + " " + i);
                break;
            }
            map.put(nums[i], i);
        }
        System.err.println("not geting");
    }
}