class Solution {
    class Node {
        Node[] children = new Node[26];
        String word;
    }
    public List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();
        for (int i = 0; i < words.length; i++) {
            Node current = root;
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                int index = word.charAt(j) - 'a';
                if (current.children[index] == null) {
                    current.children[index] = new Node();
                }
                current = current.children[index];
            }
            current.word = word;
        }
        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, result, visited);
            }
        }
        return result;
    }
    public void dfs(char[][] board, int i, int j, Node node, List<String> result, boolean[][] visited) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return;
        }
        if (visited[i][j]) {
            return;
        }
        Node next = node.children[board[i][j] - 'a'];
        if (next == null) {
            return;
        }
        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }
        visited[i][j] = true;
        dfs(board, i + 1, j, next, result, visited);
        dfs(board, i - 1, j, next, result, visited);
        dfs(board, i, j + 1, next, result, visited);
        dfs(board, i, j - 1, next, result, visited);
        visited[i][j] = false;
    }
}