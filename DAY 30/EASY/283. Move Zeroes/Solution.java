public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {1,0,3,0,12,4};
        s.moveZeroes(nums);
    }
    public void moveZeroes(int[] nums){
        int current = 0;
        int swappable = 0;
        while(swappable < nums.length){
            if(nums[swappable] != 0 && nums[current] == 0){
                nums[current] = nums[swappable];
            }
            if(nums[current] != 0) current++;
            swappable++;
        }
    }
}
