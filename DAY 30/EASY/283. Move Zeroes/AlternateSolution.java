public class AlternateSolution {
      public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {1,0,3,0,12,4};
        s.moveZeroes(nums);
    }
    public void moveZeroes(int[] nums){
        int position = 0 ;
        for(int num : nums){
            if(num != 0){
                nums[position++] = num;
            }
        }
       while(position<nums.length) position++;
    }
}
