class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        int[] indegree = new int[26];
        boolean[] present = new boolean[26];
        for (String word : words) {
            for (char c : word.toCharArray()) present[c - 'a'] = true;
        }
        for (int i = 0; i < words.length - 1; i++) {
            String first = words[i];
            String second = words[i + 1];
            int length = Math.min(first.length(), second.length());
            boolean found = false;
            for (int j = 0; j < length; j++) {
                char a = first.charAt(j);
                char b = second.charAt(j);
                if (a != b) {
                    found = true;
                    graph.putIfAbsent(a, new HashSet<>());
                    if (!graph.get(a).contains(b)) {
                        graph.get(a).add(b);
                        indegree[b - 'a']++;
                    }
                    break;
                }
            }
            if (!found && first.length() > second.length()) return "";
        }
        Queue<Character> queue = new LinkedList<>();
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (present[i]) {
                count++;
                if (indegree[i] == 0) queue.offer((char) (i + 'a'));
            }
        }
        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            char curr = queue.poll();
            result.append(curr);
            if (graph.containsKey(curr)) {
                for (char next : graph.get(curr)) {
                    indegree[next - 'a']--;
                    if (indegree[next - 'a'] == 0) queue.offer(next);
                }
            }
        }
        if (result.length() != count) return "";
        return result.toString();
    }
}