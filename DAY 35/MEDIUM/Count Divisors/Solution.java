public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.countDivisors(25));
        System.out.println(s.countDivisors(12));
    }

    // instead of counting each and every possible terms
    // use image logic instead 
    public int countDivisors(int num) {
        int totalDivisors = 0;
        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                if (i * i == num)
                    totalDivisors += 1;
                else
                    totalDivisors += 2;
            }
        }
        return totalDivisors;
    }
}
