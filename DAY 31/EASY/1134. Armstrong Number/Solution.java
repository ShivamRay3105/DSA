public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isArmStrong(153));
    }   
    public boolean isArmStrong(int x){
        String no = String.valueOf(x);
        int length = no.length();
        int checkX = 0;
        for(int i = 0; i < no.length(); i++){
            int currNo = no.charAt(i)-'0';
            checkX+=Math.powExact(currNo, length);
        }
        return checkX == x;

    }
}
