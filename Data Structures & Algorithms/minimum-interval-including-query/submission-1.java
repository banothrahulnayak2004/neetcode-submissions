class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] sortedQueries = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[] answer = new int[queries.length];
        int index = 0;
        for (int[] query : sortedQueries) {
            int value = query[0];
            while (index < intervals.length && intervals[index][0] <= value) {
                int size = intervals[index][1] - intervals[index][0] + 1;
                pq.offer(new int[]{size, intervals[index][1]});
                index++;
            }
            while (!pq.isEmpty() && pq.peek()[1] < value) pq.poll();
            answer[query[1]] = pq.isEmpty() ? -1 : pq.peek()[0];
        }
        return answer;
    }
}