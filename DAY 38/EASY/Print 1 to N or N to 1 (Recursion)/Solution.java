public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("10 to 1 started");
        s.print_10_to_1(10);
        System.out.println("10 to 1 ended");
        System.out.println();
        System.out.println("1 to 10 started");
        s.print_1_to_10(10);
        System.out.println("1 to 10 ended");
    }
    public void print_10_to_1(int n){
        if(n==0) return;
        System.out.print(n+" ");
        print_10_to_1(n-1);
    }
    int nos = 1;
    public void print_1_to_10(int n){
        if(nos > n) return;
        System.out.print(nos+++" ");
        print_1_to_10(n);
    }
}
