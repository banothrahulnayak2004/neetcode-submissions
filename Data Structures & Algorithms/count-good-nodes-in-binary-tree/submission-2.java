class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    public int dfs(TreeNode root, int max) {
        if (root == null) {
            return 0;
        }
        int count = 0;
        if (root.val >= max) {
            count = 1;
            max = root.val;
        }
        count = count + dfs(root.left, max);
        count = count + dfs(root.right, max);
        return count;
    }
}