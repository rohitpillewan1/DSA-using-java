import java.util.Arrays;

public class longestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        boolean arr[] = new boolean[26];
        String substring = "";
        String longStr = "";
            for (int i = 0; i < s.length(); i++) {
                if (arr[s.charAt(i) - 'a'] == false) {
                    substring += s.charAt(i);
                    arr[s.charAt(i) - 'a'] = true;
                } else {
                    System.out.println(substring);
                    if (longStr.length() < substring.length()) {
                        longStr = substring;
                    }
                    substring = "";
                    Arrays.fill(arr, false);
                    substring += s.charAt(i);
                    arr[s.charAt(i) - 'a'] = true;
                }
            }
        return longStr.length();
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }
}
