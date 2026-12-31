public class Solution {
    public static void main(String[] args) {
        char[] s = new char[3];
        s[0] = 'a';
        s[1] = 'b';
        s[2] = 'c';
        RecursionSolution rs = new RecursionSolution();
        rs.reverseString(s);
        for (char c : s) {
            System.out.println(c);
        }
    }

    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left <= right) {
            s[left] += s[right];
            s[right] = (char) (s[left] - s[right]);
            s[left] -= s[right];
            left++;
            right--;
        }

    }
}
