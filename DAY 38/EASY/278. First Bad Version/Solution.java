public class Solution {
    public static void main(String[] args) {
    }

    /*
     * The isBadVersion API is defined in the parent class VersionControl.
     * boolean isBadVersion(int version);
     */
    public int firstBadVersion(int n) {
        Solution s = new Solution();
        int left = 0;
        int right = n;
        int first = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid) == true && isBadVersion(mid - 1) == false) {
                first = mid;
                break;
            }
            if (s.isBadVersion(mid) == true)
                right = mid - 1;
            else if (s.isBadVersion(mid) == false)
                left = mid + 1;
        }
        return first;
    }
}
