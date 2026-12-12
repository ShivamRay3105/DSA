class Solution {
    public int[] numberOfPairs(int[] nums) {
        int leftOver = nums.length;
        int pairCounter = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.contains(num))
                set.add(num);
            else {
                pairCounter++;
                set.remove(num);
                leftOver -= 2;
            }
        }
        int[] result = new int[2];
        result[0] = pairCounter;
        result[1] = leftOver;
        return result;
    }
}