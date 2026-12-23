public class TwoPointerSolution {
    public static void main(String[] args) {
        TwoPointerSolution s = new TwoPointerSolution();
        System.out.println(s.isPalindrome(1212));
    }
public boolean isPalindrome(int x) {
        String s = String.valueOf(x);
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            if(s.charAt(left++)!=s.charAt(right--)) return false;
        }
        return true;
    }
}