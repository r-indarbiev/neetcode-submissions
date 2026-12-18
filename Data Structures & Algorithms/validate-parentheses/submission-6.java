class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> tmp = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                tmp.push(c);
                continue;
            }

            if (tmp.isEmpty()) return false;
            char o = tmp.pop();

            if ((o == '(' && c != ')')
                || (o == '[' && c != ']')
                || (o == '{' && c != '}')) return false;
        }

        return tmp.isEmpty();
    }
}
