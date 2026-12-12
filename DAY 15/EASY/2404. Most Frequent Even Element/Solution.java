import java.util.HashMap;

class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (num % 2 == 0)
                map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int max_even_freq = 0;
        int smallest_freq_num = -1;
        for (int even_num : map.keySet()) {
            int curr_freq = map.get(even_num);
            if (curr_freq > max_even_freq || (curr_freq == max_even_freq && even_num < smallest_freq_num)) {
                max_even_freq = curr_freq;
                smallest_freq_num = even_num;
            }

        }

        return smallest_freq_num;
    }
}