import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 1, 1, 2, 3, 4, 4, 5, 2 };
        System.out.println(s.findRepeatingElements(nums));
    }

    public List<Integer> findRepeatingElements(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        map.forEach((key, value) -> {
            if (value > 1)
                result.add(key);
        });
        return result;
    }
}
