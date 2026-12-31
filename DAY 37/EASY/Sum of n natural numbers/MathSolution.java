public class MathSolution {
    public static void main(String[] args) {
        MathSolution ms = new MathSolution();
        System.out.println(ms.sumOfNaturalNumbers(10));
    }
    public int sumOfNaturalNumbers(int n){
        return n*(n+1)/2;
    }
}
