import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int min = nums[0];
        List<Integer> result = new ArrayList<>();
       
        int n = min;

        for(int num : nums){
            while(n != num) {
                result.add(n++);
            }
            n++;
        }
       
        return result;
    }
}