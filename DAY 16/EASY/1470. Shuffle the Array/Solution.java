class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[nums.length];
        int i = 0;
        int j = n;
        int index = 0;
        while (i < nums.length / 2 || j < nums.length) {
            result[index++] = nums[i++];
            result[index++] = nums[j++];
        }
        return result;
    }
}