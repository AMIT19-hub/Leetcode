class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!stack.isEmpty() && (ch == stack.peek() + 1 || ch == stack.peek() - 1
                    || ch == stack.peek() + 25 || ch == stack.peek() - 25)) {
                stack.pop();

            } else {
                stack.push(ch);
            }
        }
        StringBuilder str = new StringBuilder();
        while (!stack.isEmpty()) {
            str.insert(0, stack.pop());
        }
        return str.toString();
    }
}