class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < s.length(); i += 2) {
            sb.append(s.charAt(i - 1));
            char newch = (char) (s.charAt(i - 1) + s.charAt(i) - '0');
            sb.append(newch);
        }
        if (s.length() % 2 != 0) {
            sb.append(s.charAt(s.length() - 1));
        }
        return sb.toString();
    }

}