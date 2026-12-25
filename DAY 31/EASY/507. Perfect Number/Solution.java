public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.checkPerfectNumber(28));
        System.out.println(s.checkPerfectNumber(7));
        System.out.println("HII");
    }
    public boolean checkPerfectNumber(int num){
        int checkPerfectNo = 0;
        for(int i = 1; i <= num/2; i++){
            if(num%i==0) checkPerfectNo+=i;
        }
        return checkPerfectNo == num;
    }
}
