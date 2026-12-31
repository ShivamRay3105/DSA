public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.fact(5));
    }

    public int fact(int n) {
        if (n == 0)
            return 1;
        return n * fact(n - 1);
    }
}
