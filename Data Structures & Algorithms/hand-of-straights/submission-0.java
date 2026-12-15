class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;

        java.util.TreeMap<Integer, Integer> map = new java.util.TreeMap<>();

        for (int n : hand)
            map.put(n, map.getOrDefault(n, 0) + 1);

        while (!map.isEmpty()) {
            int first = map.firstKey();

            for (int i = 0; i < groupSize; i++) {
                int card = first + i;

                if (!map.containsKey(card)) return false;

                if (map.get(card) == 1)
                    map.remove(card);
                else
                    map.put(card, map.get(card) - 1);
            }
        }

        return true;
    }
}