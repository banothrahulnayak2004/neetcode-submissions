class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> ticket : tickets) {
            graph.computeIfAbsent(ticket.get(0), key -> new PriorityQueue<>()).offer(ticket.get(1));
        }
        LinkedList<String> result = new LinkedList<>();
        dfs("JFK", graph, result);
        return result;
    }
    private void dfs(String from, Map<String, PriorityQueue<String>> graph, LinkedList<String> result) {
        PriorityQueue<String> pq = graph.get(from);
        while (pq != null && !pq.isEmpty()) {
            dfs(pq.poll(), graph, result);
        }
        result.addFirst(from);
    }
}