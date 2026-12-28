public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.addFractions("7/30", "11/42"));
        System.out.println(s.addFractions("3/4", "1/7"));
        System.out.println(s.addFractions("5/2", "1/2"));
    }
     public String addFractions(String frac1, String frac2) {
        String numerator = "1";
        String denominator = "1";

        // fraction 1 number extraction
        String[] nos1 = frac1.split("/");
        int numerator1 = Integer.parseInt(nos1[0]);
        int denominator1 = Integer.parseInt(nos1[1]);

        // fraction 2 number extraction
        String[] nos2 = frac2.split("/");
        int numerator2 = Integer.parseInt(nos2[0]);
        int denominator2 = Integer.parseInt(nos2[1]);

        // finding commonDenominator
        int commonDenominator = LCM(denominator1,denominator2);

        // finding common multiplier for numerator 1
        int commonMultiplier1 = commonDenominator/denominator1;
        
        // finding common multiplier for numerator 2
        int commonMultiplier2 = commonDenominator/denominator2;

        // multiplying numerator 1
        numerator1*=commonMultiplier1;

        // multiplying numerator 2
        numerator2*=commonMultiplier2;

        int commonNumerator = numerator1+numerator2;

        int commonDivisor = GCD(commonNumerator,commonDenominator);

        commonNumerator/=commonDivisor;
        commonDenominator/=commonDivisor;

        numerator = String.valueOf(commonNumerator);
        denominator = String.valueOf(commonDenominator);

        return numerator+"/"+denominator;
    }

    public int LCM(int n1, int n2){
        return (n1/GCD(n1,n2)*n2);
    }
    public int GCD(int n1, int n2){
        if(n2 == 0) return n1;
        return GCD(n2,n1%n2);
    }
}
