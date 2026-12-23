public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.addDigits(38));
    }
    public int addDigits(int num){
        if(num<10) return num;
        int nextNumber = 0;
        String s = String.valueOf(num);
        while (true) {
            nextNumber = 0;
            for(int i = 0; i < s.length(); i++){
                nextNumber+=s.charAt(i)-'0';
            }
            if (nextNumber<10) break;
            s = String.valueOf(nextNumber);
        }
        return nextNumber;
    }
}
