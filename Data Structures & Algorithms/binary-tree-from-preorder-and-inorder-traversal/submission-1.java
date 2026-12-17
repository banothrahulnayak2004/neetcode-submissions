class Solution {
    int preIndex;
    Map<Integer, Integer> map;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        preIndex = 0;
        return build(preorder, 0, inorder.length - 1);
    }
    TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }
        int val = preorder[preIndex];
        preIndex++;
        TreeNode node = new TreeNode(val);
        int mid = map.get(val);
        node.left = build(preorder, left, mid - 1);
        node.right = build(preorder, mid + 1, right);
        return node;
    }
}