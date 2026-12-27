public class BruteForceApproach {
    public static void main(String[] args) {
        BruteForceApproach s = new BruteForceApproach();
        System.out.println(s.GCD(18, 48));
    }
    public int GCD(int n1, int n2) {
        int minNo = Math.min(n1,n2);
        int gcd = 1;
        for(int i = 1; i <= minNo; i++){
            if(n1%i==0 && n2%i==0) gcd = i;
        }
        return gcd;
    }
}
