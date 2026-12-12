import java.util.List;

class Solution {
    public int minimumIndex(List<Integer> nums) {
        int dominant = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0)
                dominant = num;
            if (num == dominant)
                count++;
            else
                count--;
        }

        int freq = 0;
        for (int num : nums) {
            if (num == dominant)
                freq++;
        }
        int f1 = 0;
        int f2 = freq;

        for (int i = 0; i < nums.size() - 1; i++) {
            if (nums.get(i) == dominant) {
                f1++;
                f2--;
            }
            if ((f1 * 2 > (i + 1))
                    &&
                    (f2 * 2 > nums.size() - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}