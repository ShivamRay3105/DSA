class Solution {

    public static void main(String[] args) {
        Solution s = new Solution();
        String s1 = "abcd";
        String s2 = "abcde";
        System.out.println(s.findTheDifference(s1, s2));
    }
    public char findTheDifference(String s, String t) {
        int[] freq = new int[26];
        char result='a';
        
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i = 0 ; i < t.length(); i++){
            char ch = t.charAt(i);
            freq[ch-'a']--;
        }
        for(int i = 0; i < freq.length ; i++){
            if(freq[i] == -1){
                result = (char)(i+97);
            }
        }
        return result;
    }
}