class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        String s1 = "bb";
        String s2 = "asdbasc";
        System.out.println(s.isSubsequence(s1, s2));
    }
    public boolean isSubsequence(String s, String t) {
        if(s.length() == 0) return true;
        if(t.length() == 0) return false;
        if(t.length()<s.length()) return false;
        int si = 0 ;
        int ti = 0 ;
        while(ti<t.length()){
            if(s.charAt(si) == t.charAt(ti)) si++;
            ti++;
            if(si == s.length()) return true;
            if (ti == t.length()) break;
        }
        return false;
    }
}