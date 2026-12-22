import java.util.Arrays;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minDeletion("aabbb", 1));
    }
    public int minDeletion(String s, int k){
        if(k>s.length()) return 0;
        int[] freq = new int[26];
        for(int i = 0; i < s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int minDeletionCount = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(freq[i] == 0) continue;
            if(k>=26-i) break;
            while(freq[i]>0){
                minDeletionCount++;
                freq[i]--;
            }
        }
        return minDeletionCount;
    }
}
