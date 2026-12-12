public class OptimalSolution {
    public int majorityElement(int[] nums) {
        // boyer-moore voting algorithm

        int element = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0)
                element = num;

            if (num == element)
                count++;
            else
                count--;
        }
        return element;
    }

}
