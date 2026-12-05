class Solution {
    public String resultingString(String s) {
        int n = s.length();
        if (n == 0)
            return "";
        Stack<Character> stack = new Stack<>();
        StringBuilder helper = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (!stack.isEmpty()) {
                char c1 = stack.peek();
                char c2 = s.charAt(i);
                int diff = Math.abs(c1 - c2);
                if (Math.min(diff, 26 - diff) == 1) {
                    stack.pop();
                } else {
                    stack.push(c2);
                }
            } else {
                stack.push(s.charAt(i));
            }
        }

        while (!stack.isEmpty()) {
            helper.append(stack.pop());
        }

        String result = helper.reverse().toString();

        if (result.length() == 0)
            return "";
        else
            return result;
    }
}