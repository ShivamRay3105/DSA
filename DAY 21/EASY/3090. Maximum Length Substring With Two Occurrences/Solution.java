import java.util.HashMap;

class Solution {
    public int maximumLengthSubstring(String s) {
        int maxLength = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        for (char c : s.toCharArray()) {
            if (right == s.length())
                break;
            map.put(c, map.getOrDefault(c, 0) + 1);
            while (map.get(c) > 2) {
                map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }
        return maxLength;
    }
}
