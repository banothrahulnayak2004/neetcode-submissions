class WordDictionary {
    class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }
    Node root;
    public WordDictionary() {
        root = new Node();
    }
    public void addWord(String word) {
        Node current = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (current.children[index] == null) {
                current.children[index] = new Node();
            }
            current = current.children[index];
        }
        current.isEnd = true;
    }
    public boolean search(String word) {
        return dfs(word, 0, root);
    }
    public boolean dfs(String word, int index, Node node) {
        if (index == word.length()) {
            return node.isEnd;
        }
        char ch = word.charAt(index);
        if (ch == '.') {
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null && dfs(word, index + 1, node.children[i])) {
                    return true;
                }
            }
            return false;
        } else {
            Node next = node.children[ch - 'a'];
            if (next == null) {
                return false;
            }
            return dfs(word, index + 1, next);
        }
    }
}