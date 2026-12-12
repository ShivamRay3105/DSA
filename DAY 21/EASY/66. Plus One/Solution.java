class Solution {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 1, 2, 4};
        int[] result = s.plusOne(nums);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
    public int[] plusOne(int[] digits) {
        int pointer = digits.length - 1;
        while (digits[pointer] == 9) {
            if (pointer == 0 && digits[pointer] == 9) {
                int[] result = new int[digits.length + 1];
                result[0] = 1;
                return result;
            }
            digits[pointer] = 0;
            pointer--;
        }
        digits[pointer]++;
        return digits;
    }
}
