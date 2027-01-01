public class Solution1 {
    public static void main(String[] args) {
        Solution1 s = new Solution1();
        System.out.println(s.myPow(2.000, 10));
    }
     public double myPow(double x, int n) {
        long N = n;
        if(N==1) return x;
        N = Math.abs(N);
       return x * myPow(x, n-1);
    }
}
