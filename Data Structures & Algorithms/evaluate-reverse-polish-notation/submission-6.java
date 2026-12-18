class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> tmp = new Stack<>();

        for (String str : tokens) {
            

            switch (str) {
                case "+" -> tmp.push(tmp.pop() + tmp.pop());
                case "-" -> {
                    int x = tmp.pop();
                    tmp.push(tmp.pop() - x);
                }
                case "*" -> tmp.push(tmp.pop() * tmp.pop());
                case "/" -> {
                    int x = tmp.pop();
                    tmp.push(tmp.pop() / x);
                }
                default -> {
                    tmp.push(Integer.parseInt(str));
                }
            }
        }

        return tmp.pop();
    }
}
