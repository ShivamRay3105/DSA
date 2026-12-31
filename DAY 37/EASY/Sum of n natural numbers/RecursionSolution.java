public class RecursionSolution {
    public static void main(String[] args) {
        RecursionSolution rs = new RecursionSolution();
        System.out.println(rs.sumOfNaturalNumbers(10));
    }
    int sum = 0;
    public int sumOfNaturalNumbers(int n){
        if(n==0) return sum;
        sum+=n--;
        return sumOfNaturalNumbers(n);
    }
}
