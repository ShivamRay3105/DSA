public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.fib(10));
    }
    public int fib(int n){
        if(n == 0) return 0;
        if(n == 1) return 1;
        return fib(n-1)+fib(n-2);
    }
}
