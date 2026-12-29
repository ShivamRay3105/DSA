import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 4, 1, 4, 4, 2 };
        System.out.println(s.findNonRepeatingElements(nums));
    }

    public List<Integer> findNonRepeatingElements(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        map.forEach((key, value) -> {
            if (value == 1)
                result.add(key);
        });
        return result;
    }
}
