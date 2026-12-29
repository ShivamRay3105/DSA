import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {1, 2, 2, 1, 3};
        System.out.println(s.countFrequencies(nums));

    }
      public List<List<Integer>> countFrequencies(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        map.forEach((key,value)->result.add(List.of(key,value)));
        return result;
       
    }
}
