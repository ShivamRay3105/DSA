public class OptimalApproach {
    public static void main(String[] args) {
        BruteForceSolution s = new BruteForceSolution();
        System.out.println(s.LCM(14, 8));
        System.out.println(s.LCM(3, 5));

    }
    public int LCM(int n1,int n2){
        return (n1/GCD(n1, n2) * n2);
    }
    public int GCD(int n1, int n2){
        if(n2 == 0) return n1;
        return GCD(n2, n1%n2);
    }
}
