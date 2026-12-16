class Solution {

    public String encode(List<String> strs) {

        StringBuilder out = new StringBuilder();

        int iterations = strs.size();

        for (int i = 0; i < iterations; i++) {

            String str = strs.removeFirst();

            out.append(Integer.toString(str.length())).append("#").append(str);
        }

        return out.toString();
    }

    public List<String> decode(String str) {

        List<String> out = new ArrayList<>();
        String myStr = str;

        while (myStr.length() > 0) {

            int myIdx = myStr.indexOf('#');
            int length = Integer.parseInt(myStr.substring(0, myIdx));

            out.addLast(myStr.substring(++myIdx, myIdx + length));
            myStr = myStr.substring(myIdx + length);
        }

        return out;
    }
}
