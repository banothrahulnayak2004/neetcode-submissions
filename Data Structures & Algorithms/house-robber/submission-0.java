class Solution {
    public int rob(int[] nums) {
        int prev = 0;
        int current = 0;
        for (int num : nums) {
            int temp = Math.max(current, prev + num);
            prev = current;
            current = temp;
        }
        return current;
    }
}