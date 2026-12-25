public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.replaceZerosWithOnes(100));
    }
    public int replaceZerosWithOnes(int N) {
        String no = String.valueOf(N);
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < no.length(); i++){
            if(no.charAt(i)-'0' == 0){
                sb.append("1");
            } else sb.append(no.charAt(i));
        }
        return Integer.parseInt(sb.toString());
    }
}
