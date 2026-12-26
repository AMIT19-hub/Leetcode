class Solution {
    Map<Character, String> map = new HashMap<>();

    public List<String> letterCombinations(String digits) {
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        List<String> ans = new ArrayList<>();
        backtrack(0, digits, new StringBuilder(), ans);
        return ans;
    }

    void backtrack(int idx, String digits, StringBuilder sb, List ans) {
        if (sb.length() == digits.length()) {
            ans.add(sb.toString());
            return;
        }
        String choices = map.get(digits.charAt(idx));
        for (char choice : choices.toCharArray()) {
            sb.append(choice);
            backtrack(idx + 1, digits, sb, ans);
            
            // by backtracking we are removing last added char because sb reference accessible to everywhere and it add duplicate value
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}