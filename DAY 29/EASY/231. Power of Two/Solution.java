public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isPowerOfTwo(6));
    }
    public boolean isPowerOfTwo(int n){
        if(n<1) return false;
        while(n>1){
            if(n%2 != 0) return false;
            n/=2;
        }
        return true;
    }
}
