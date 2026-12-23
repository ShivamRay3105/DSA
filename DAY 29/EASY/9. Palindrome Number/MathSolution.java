public class MathSolution {
    public static void main(String[] args) {
        MathSolution s = new MathSolution();
        System.out.println(s.isPalindrome(123));
    }
    public boolean isPalindrome(int x){
        if(x<0) return false;
        int orignal = x;
        int reverse = 0;
        while(x>0){
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x /= 10;
        }
        return orignal == reverse;
    }
}
