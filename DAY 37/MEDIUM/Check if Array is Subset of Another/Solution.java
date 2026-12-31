import java.util.HashSet;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isSubset(new int[]{1, 3, 4, 5, 2}, new int[]{2, 4, 3, 1, 7, 5, 15}));
    }
     public boolean isSubset(int[] arr1, int[] arr2) {
        Set<Integer> set = new HashSet<>();
        for(int a : arr1){
            set.add(a);
        }
        for(int a : arr2){
            if(set.contains(a)){
                set.remove(a);
            }
        }
        if(set.size()==0) return true;
        else return false;
    }
}
