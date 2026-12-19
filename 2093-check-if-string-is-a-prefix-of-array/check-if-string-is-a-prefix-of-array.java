class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for (int i = 0; i < words.length; i++) {

            int len = words[i].length();
            if (j + len > s.length() || !s.substring(j, j + len).equals(words[i])) {
                return false;
            }
            j += len;
            if (j == s.length()) {
                return true;
            }
        }
        return false;
    }
}