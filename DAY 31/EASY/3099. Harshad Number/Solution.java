public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.sumOfTheDigitsOfHarshadNumber(18));
        System.out.println(s.sumOfTheDigitsOfHarshadNumber(23));
    }
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int checkX = 0;
        String no = String.valueOf(x);
        for(int i = 0; i < no.length(); i++){
            checkX+=no.charAt(i)-'0';
        }
        return x%checkX==0?checkX:-1;
    }
}