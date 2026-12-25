
public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isStrong(40585));
        System.out.println(s.isStrong(10));
    }
    public boolean isStrong(int x){
        String no = String.valueOf(x);
        int checkX = 0;
        for(int i = 0; i < no.length(); i++){
            int currNo = no.charAt(i)-'0';
            int currNoFact = 1;
            while(currNo>1){
                currNoFact*=currNo--;
            }
            checkX+=currNoFact;
        }
        return checkX == x;
    }
}
