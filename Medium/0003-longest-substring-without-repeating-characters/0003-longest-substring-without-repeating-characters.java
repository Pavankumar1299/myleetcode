class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        Set<Character> seen = new HashSet<>();

        int maxLen = 0;

        while (right < s.length()) {
            if (!seen.contains(s.charAt(right))) {
                seen.add(s.charAt(right));
                right++;
                int len = right - left;
                maxLen = Math.max(maxLen, len);
            } else {
                seen.remove(s.charAt(left));
                left++;
            }
        }
        return maxLen;
    }
}