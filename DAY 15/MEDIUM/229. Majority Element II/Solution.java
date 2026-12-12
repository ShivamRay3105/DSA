import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        // using boyer-moore voting algorithm

        int element1 = 0;
        int count1 = 0;
        int element2 = 0;
        int count2 = 0;

        for (int num : nums) {

            if (count1 == 0 && num != element2) {
                element1 = num;
            } else if (count2 == 0 && num != element1) {
                element2 = num;
            }
            if (num == element1)
                count1++;
            else if (num == element2)
                count2++;
            else {
                count1--;
                count2--;
            }
        }
        List<Integer> result = new ArrayList<>();

        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == element1)
                count1++;
            if (num == element2)
                count2++;
        }

        if (count1 >= (nums.length / 3) + 1)
            result.add(element1);
        if (count2 >= (nums.length / 3) + 1 && element1 != element2)
            result.add(element2);
        return result;
    }
}