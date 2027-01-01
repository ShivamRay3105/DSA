public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.uniquePaths(3, 2));
    }
     public int uniquePaths(int m, int n) {
        return helper(0, 0, m, n);
    }

    public int helper(int i, int j, int m, int n) {
        if (i == m - 1 && j == n - 1)
            return 1;
        if (i >= m || j >= n)
            return 0;
        return helper(i, j + 1,m,n) + helper(i + 1, j,m,n);
    }
}
