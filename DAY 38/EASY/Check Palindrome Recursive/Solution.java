public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        s.checkPalindrome(555, 0, String.valueOf(555).length()-1);
        s.checkPalindrome(121, 0, String.valueOf(121).length()-1);
        s.checkPalindrome(-121, 0, String.valueOf(Math.abs(-121)).length()-1);
        s.checkPalindrome(45, 0, String.valueOf(45).length()-1);

    }

    public void checkPalindrome(int num, int left, int right) {
        if (left >= right) {
            System.out.println("true");
            return;
        }

        num = Math.abs(num);
        String no = String.valueOf(num);
        if (no.charAt(left) != no.charAt(right)) {
            System.out.println("false");
            return;
        }

        checkPalindrome(num, left + 1, right - 1);
    }
}
