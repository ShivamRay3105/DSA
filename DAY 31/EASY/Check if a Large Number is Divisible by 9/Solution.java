import java.math.BigInteger;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isDivisibleBy9("69354"));
        System.out.println(s.isDivisibleBy9("234567876799333"));
    }
    public boolean isDivisibleBy9(String s) {
        int checkS = 0;
        for(int i = 0; i < s.length(); i++){
            checkS+=s.charAt(i)-'0';
        }
        return checkS%9==0?true:false;
    }
}