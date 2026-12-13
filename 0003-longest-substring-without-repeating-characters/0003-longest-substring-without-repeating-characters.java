class Solution {
    public int lengthOfLongestSubstring(String s) {
        String result = "";
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

           while (result.indexOf(ch) != -1) {
                result = result.substring(1);
            }

            result += ch;
            maxLength = Math.max(maxLength, result.length());
        }

        return maxLength;
    }
}