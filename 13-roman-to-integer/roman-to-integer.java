class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int res = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            int chVal = map.get(ch);
            if (i > 0 && map.get(s.charAt(i - 1)) < chVal) {
                res += chVal - map.get(s.charAt(i - 1));
                i--;
            } else {
                res += chVal;
            }
        }
        return res;
    }
}