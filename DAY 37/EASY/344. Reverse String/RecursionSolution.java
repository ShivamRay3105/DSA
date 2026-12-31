public class RecursionSolution {
    public static void main(String[] args) {
        char[] s = new char[3];
        s[0] = 'a';
        s[1] = 'b';
        s[2] = 'c';
        RecursionSolution rs = new RecursionSolution();
        rs.reverseString(s);
        for(char c : s){
            System.out.println(c);
        }
    }
    public void reverseString(char[] s){
        recursiveReverse(s,0,s.length-1);
    }
    public void recursiveReverse(char[] s, int left, int right){
        if(left>=right) return;
        s[left]+=s[right];
        s[right] = (char)(s[left]-s[right]);
        s[left]-=s[right];
        recursiveReverse(s, left+1, right-1);
    }
}
