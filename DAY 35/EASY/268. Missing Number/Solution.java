public class Solution {
    public static void main(String[] args) {
        int[] nums = { 3, 0, 1 };
        Solution s = new Solution();
        System.out.println(s.missingNumber(nums));
    }

    public int missingNumber(int[] nums) {
        int currentSum = 0;
        for (int num : nums) {
            currentSum += num;
        }
        return ((nums.length * (nums.length + 1)) / 2) - currentSum;
    }
}
