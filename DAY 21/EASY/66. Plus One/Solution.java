class Solution {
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
