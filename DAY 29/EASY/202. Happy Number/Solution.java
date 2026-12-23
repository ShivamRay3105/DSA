import java.util.HashSet;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isHappyN(1));
        System.out.println(s.isHappyN(2));
        System.out.println(s.isHappyN(19));
    }
    public boolean isHappyN(int n){
        Set<Integer> set = new HashSet<>();
        String s = String.valueOf(n);
        while(true){
            int nextNumber = 0;
            for(int i = 0; i < s.length();i++){
                int digit = s.charAt(i)-'0';
                nextNumber+=digit * digit;
            }
            if(nextNumber == 1) break;
            if(set.contains(nextNumber)) return false;
            set.add(nextNumber);
            s = String.valueOf(nextNumber);
        }
        return true;
    }
}
