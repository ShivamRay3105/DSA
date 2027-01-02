public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.secondHighest("awuoh27dbgb63bd8n3hd62n"));
    }
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        int[] freq = new int[10];
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < 97) {
                freq[s.charAt(i) - 48]++;
            }
        }
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                if (i > largest) {
                    secondLargest = largest;
                    largest = i;
                } else if (i < largest && i > secondLargest) {
                    secondLargest = i;
                }
            }

        }
        return secondLargest > -1 ? secondLargest: -1;
    }
}