public class Solution {
    public static void main(String[] args){
        Solution s = new Solution();
        int[] nums = {1,2,1,1};
        int result = s.rob(nums);
        System.out.println(result);
    }
    public int rob(int[] nums) {
        int[] maxStealFront = new int[nums.length-1];
        int[] maxStealBack = new int[nums.length-1];
        if(nums.length == 1) return nums[0];
        if(nums.length == 2 ) return Math.max(nums[0], nums[1]);
        if(nums.length == 3) return Math.max(Math.max(nums[0],nums[1]),Math.max(nums[1],nums[2]));
        
        maxStealFront[0] = nums[0];
        maxStealFront[1] = nums[1];

        for(int i = 2; i < maxStealFront.length ; i++){
            maxStealFront[i] = Math.max(maxStealFront[i-1], nums[i]+maxStealFront[i-2]);
        }

        maxStealBack[0] = nums[1];
        maxStealBack[1] = Math.max(nums[1],nums[2]);
        for(int i = 2; i < maxStealBack.length; i++){
            maxStealBack[i] = Math.max(maxStealBack[i-1], nums[i+1] + maxStealBack[i-2]);
        }

        return Math.max(maxStealBack[maxStealFront.length-1], maxStealFront[maxStealBack.length-1]);

    }
}
