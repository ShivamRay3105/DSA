class Solution {
    public static void main(String[] args){
        Solution s = new Solution();
        String[] words1 = {"aa","aaa","fjaklfj"};
        String[] words2 = {"aaaaaaa"};
        System.out.println(s.isPrefixString("aaaaaaa", words1));
        System.out.println(s.isPrefixString("aaaaaaa", words2));

    }
    public boolean isPrefixString(String s, String[] words) {
        // concatinatedString == cs
        // wordsIterator == wi
        // iterator = i
        StringBuilder cs = new StringBuilder();
        int i = 0;
        int wi = 0;
        if(s.length()<words[0].length()) return false;
        while(i<s.length()){
            if(wi>=words.length && i>=cs.length()) return false;
            if(i>=cs.length()){
                cs.append(words[wi++]);
                if(s.length()<cs.length()) return false;
            }
            if(s.charAt(i) != cs.charAt(i)) return false;
            i++;
        }
        return true;
    }
}