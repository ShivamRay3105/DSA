import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.leaders(new int[] { 16, 17, 4, 3, 5, 2 }));
        System.out.println(s.leaders(new int[] { 1, 2, 5, 3, 1, 2 }));
        System.out.println(s.leaders(new int[] { 3, 2, 5, 3, 1, 2 }));
    }

    public List<Integer> leaders(int[] nums) {
        int max = nums[nums.length - 1];
        List<Integer> result = new ArrayList<>();
        result.add(max);
        for (int i = nums.length - 2; i > -1; i--) {
            if (nums[i] > max) {
                result.addFirst(nums[i]);
                max = nums[i];
            }
        }
        return result;
    }
}
