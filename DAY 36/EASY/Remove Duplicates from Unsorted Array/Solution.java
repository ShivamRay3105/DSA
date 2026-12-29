import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        List<Integer> arr = new ArrayList<>();
        arr.add(7);
        arr.add(5);
        arr.add(8);
        arr.add(2);
        arr.add(8);
        arr.add(7);
        arr.add(7);
        List<Integer> result = s.removeDuplicates(arr);
        System.out.println(result);
    }

    public List<Integer> removeDuplicates(List<Integer> arr) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> uniqueSet = new HashSet<>();
        for (int num : arr) {
            if (!uniqueSet.contains(num)) {
                uniqueSet.add(num);
                result.add(num);
            }
        }

        return result;

    }
}
