class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    queue.add(new int[]{i, j});
                }
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int distance = 0;
        while (!queue.isEmpty()) {
            distance++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int row = cell[0];
                int col = cell[1];
                for (int j = 0; j < dirs.length; j++) {
                    int newRow = row + dirs[j][0];
                    int newCol = col + dirs[j][1];
                    if (newRow < 0 || newCol < 0 || newRow >= grid.length || newCol >= grid[0].length) {
                        continue;
                    }
                    if (grid[newRow][newCol] != 2147483647) {
                        continue;
                    }
                    grid[newRow][newCol] = distance;
                    queue.add(new int[]{newRow, newCol});
                }
            }
        }
    }
}