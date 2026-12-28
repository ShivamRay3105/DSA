public class BruteForceSolution {
    public static void main(String[] args) {
        BruteForceSolution s = new BruteForceSolution();
        System.out.println(s.LCM(14, 8));
        System.out.println(s.LCM(3, 5));

    }

    public int LCM(int n1, int n2) {

        // both are odd
        // int minNo = Math.min(n2, n1);
        // int maxNo = Math.max(n2, n1);
        // if (maxNo % 2 != 0 && minNo % 2 != 0) {

        // if (maxNo % minNo == 0)
        // return maxNo;
        // }

        // 1 of them is odd

        int minNo = Math.min(n2, n1);
        int maxNo = Math.max(n2, n1);
        for (int i = 1; i < 1000; i++) {
            if ((maxNo * i) % minNo == 0) {
                maxNo *= i;
                break;
            }
        }

        return maxNo;
    }
}
