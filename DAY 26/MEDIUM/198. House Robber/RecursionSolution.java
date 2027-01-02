public class RecursionSolution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 1, 2, 3, 7, 1, 10 };
        System.out.println(s.rob(nums));
    }

    public int rob(int[] nums) {
        return robFrom(nums, 0);
    }

    public int robFrom(int[] nums, int currentHouse) {
        if (currentHouse >= nums.length)
            return 0;
        int pick = nums[currentHouse] + robFrom(nums, currentHouse + 2);
        int notPick = robFrom(nums, currentHouse + 1);
        return Math.max(pick, notPick);
    }

}
