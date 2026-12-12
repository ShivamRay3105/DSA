import java.util.ArrayList;
import java.util.List;

class Solution {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 5,4,3,8 };
        int[] result = s.resultArray(nums);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
    public int[] resultArray(int[] nums) {
        int[] result = new int[nums.length];
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        arr1.add(nums[0]);
        arr2.add(nums[1]);

        for (int i = 2; i < nums.length; i++) {
            if (arr1.get(arr1.size() - 1) > arr2.get(arr2.size() - 1)) {
                arr1.add(nums[i]);
            } else {
                arr2.add(nums[i]);
            }
        }

        int r = 0;
        for (int i = 0; i < arr1.size(); i++) {
            result[r++] = arr1.get(i);
        }
        for (int i = 0; i < arr2.size(); i++) {
            result[r++] = arr2.get(i);
        }
        return result;
    }
}