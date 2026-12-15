class Solution {
    public boolean isValid(String s) {
        
        char[] cA = s.toCharArray();
        Stack<Character> allPerenth = new Stack<>();
        
        for (int i = 0; i < cA.length; i++) {

            char c = cA[i];

            if (c == '(' || c == '{' || c == '[') allPerenth.push(c);
            else if (allPerenth.isEmpty()) return false;
            else {

                char cb = allPerenth.pop();

                if (cb == '(' && c != ')') return false;
                if (cb == '[' && c != ']') return false;
                if (cb == '{' && c != '}') return false;
            }
        }

        return allPerenth.isEmpty();
    }
}
