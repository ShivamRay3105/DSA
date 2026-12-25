public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.sumOfDigits(12345));
        System.out.println(s.sumOfDigits(12));
        System.out.println(s.sumOfDigits(1));
    }
    public int sumOfDigits(int n){
       String no = String.valueOf(n);
       int result = 0;
       for(int i = 0; i < no.length(); i++){
            result+=no.charAt(i)-'0';
       }
       return result;
    }
}
