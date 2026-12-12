class Solution {
    int sum = 0;

    public int sumOfLeftLeaves(TreeNode root) {
        return leftLeafSum(root, 0);
    }

    public int leftLeafSum(TreeNode root, int sum) {
        if (root == null)
            return 0;
        if (root.left != null && root.left.left == null && root.left.right == null)
            sum += root.left.val;
        return sum + leftLeafSum(root.left, 0) + leftLeafSum(root.right, 0);
    }

}