public class Solution {
    public static void main(String[] args){
        Solution s = new Solution();
        int[] nums = {4,1,2,7,5,3,1};
        System.out.println(s.rob(nums));
    }
     public int rob(int[] nums) {
           if(nums.length == 1) return nums[0];
        if(nums.length == 2) return Math.max(nums[0],nums[1]);
        int[] sequenceHighest = new int[nums.length];
        sequenceHighest[0] = nums[0];
        sequenceHighest[1] = Math.max(nums[1],nums[0]);

        for(int i = 2; i < nums.length; i++){
            sequenceHighest[i] = Math.max(sequenceHighest[i-1],nums[i]+sequenceHighest[i-2]);
        }
        return sequenceHighest[sequenceHighest.length-1];
     }
}
