public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.climbStairs(44)); // max accepted value
    }

    public int climbStairs(int n) {
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;
        return climbStairs(n - 1) + climbStairs(n - 2);
    }

    // NOTE : above solution accepts atmost 44 as an input
    // • n = 44: 1.618⁴⁴ ≈ 1.57 billion operations
    // • n = 44: 2⁴⁴ = 17,592,186,044,416 (~17.6 trillion operations)

    // next inputs will give TLE 
    // • n = 45: 1.618⁴⁵ ≈ 2.54 billion operations
    // • n = 45: 2⁴⁵ = 35,184,372,088,832 (~35.2 trillion operations)

    // • n = 46: 1.618⁴⁶ ≈ 4.11 billion operations
    // • n = 46: 2⁴⁶ = 70,368,744,177,664 (~70.4 trillion operations)

}