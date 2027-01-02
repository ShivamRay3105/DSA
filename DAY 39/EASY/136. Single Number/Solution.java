public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.singleNumber(new int[]{1,2,3,2,1}));
    }
    public int singleNumber(int[] nums){
        int result = 0;
        for(int num : nums){
            result^=num;
        }
        return result;
    }
}
