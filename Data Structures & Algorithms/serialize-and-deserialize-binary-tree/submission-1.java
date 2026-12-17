class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfs(root, sb);
        return sb.toString();
    }
    void dfs(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("N,");
            return;
        }
        sb.append(node.val).append(",");
        dfs(node.left, sb);
        dfs(node.right, sb);
    }
    int index;
    String[] arr;
    public TreeNode deserialize(String data) {
        arr = data.split(",");
        index = 0;
        return build();
    }
    TreeNode build() {
        String val = arr[index];
        index++;
        if (val.equals("N")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = build();
        node.right = build();
        return node;
    }
}