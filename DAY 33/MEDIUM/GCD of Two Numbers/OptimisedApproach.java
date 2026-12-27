public class OptimisedApproach {
    public static void main(String[] args) {
        BruteForceApproach s = new BruteForceApproach();
        System.out.println(s.GCD(48,18));
    }
    public int GCD(int n1, int n2) {
       
        // Euclidean algorithm states that gcd(a,b) == gcd(a-b,b) where a>b
        // this implies that , gcd(a,b) = gcd(b,a%b) where a>b 
        // && keeping the left number as max as the A%b answer would be like (a%b<=b)
        // we need to do this till one of the numbers is 0
        // if one of the two becomes 0, the other one is gcd(a,b)

        if(n2 == 0) return n1;
        return GCD(n2, n1%n2);
         
    }
}
