class CountSquares {
    private List<int[]> points;
    private Map<String, Integer> freq;
    public CountSquares() {
        points = new ArrayList<>();
        freq = new HashMap<>();
    }
    public void add(int[] point) {
        points.add(point);
        String key = point[0] + "," + point[1];
        freq.put(key, freq.getOrDefault(key, 0) + 1);
    }
    public int count(int[] point) {
        int x = point[0];
        int y = point[1];
        int answer = 0;
        for (int[] p : points) {
            if (p[0] != x && Math.abs(p[0] - x) == Math.abs(p[1] - y)) {
                int first = freq.getOrDefault(x + "," + p[1], 0);
                int second = freq.getOrDefault(p[0] + "," + y, 0);
                answer += first * second;
            }
        }
        return answer;
    }
}