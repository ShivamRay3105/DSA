class Solution {
    public int firstUniqChar(String s) {
        int ans = -1;
        char ch = s.charAt(0);
        HashMap<Character, Integer> map = new HashMap<>();
        HashSet<Character> duplicateCharacters = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i)))
                map.put(s.charAt(i), i);
            else {
                duplicateCharacters.add(s.charAt(i));
            }
        }
        int index = 0;
        while (index < s.length()) {
            for (char c : map.keySet()) {
                if (map.get(c) == index && !duplicateCharacters.contains(c)) {
                    ans = index;
                    return ans;
                }
            }
            index++;
        }
        return ans;
    }
}