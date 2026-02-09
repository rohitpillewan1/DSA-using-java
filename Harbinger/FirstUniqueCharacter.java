import java.util.LinkedHashMap;


public class FirstUniqueCharacter {
    public static int firstUniqChar(String s) {
        LinkedHashMap<Character, Integer> map = new  LinkedHashMap<>();
        map.put(s.charAt(0), 1);
        for (int i = 1; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            } else {
                map.put(s.charAt(i), 1);
            }
        }
        System.out.println(map);
        char ans = ' ';
        for (char ch : map.keySet()) {
            if (map.get(ch) == 1) {
                ans = ch;
                break;
            }
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ans) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int ans = firstUniqChar("leetcode");
        System.out.println(ans);
    }
}
