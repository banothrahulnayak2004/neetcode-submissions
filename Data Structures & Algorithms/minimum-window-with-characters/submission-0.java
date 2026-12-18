class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";
        Map<Character, Integer> need = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        Map<Character, Integer> window = new HashMap<>();
        int have = 0;
        int needCount = need.size();
        int left = 0;
        int ansLen = Integer.MAX_VALUE;
        int ansLeft = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);
            if (need.containsKey(c) && window.get(c).equals(need.get(c))) {
                have++;
            }
            while (have == needCount) {
                if (right - left + 1 < ansLen) {
                    ansLen = right - left + 1;
                    ansLeft = left;
                }
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }
        if (ansLen == Integer.MAX_VALUE) return "";
        return s.substring(ansLeft, ansLeft + ansLen);
    }
}