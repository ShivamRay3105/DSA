class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int freq = s.length();
        StringBuilder result = new StringBuilder();
        while (freq > 0) {
            for (char c : map.keySet()) {
                if (map.get(c) == freq) {
                    int counter = freq;
                    while (counter-- > 0) {
                        result.append(c);
                    }
                }
            }
            freq--;
        }
        return result.toString();
    }
}