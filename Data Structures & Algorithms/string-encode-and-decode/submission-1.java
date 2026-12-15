class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";

        StringBuilder out = new StringBuilder();

        for (String str : strs) {

            int length = str.length();
            out.append(length).append("#").append(str);
        }

        return out.toString();
    }

    public List<String> decode(String str) {
        
        String copy = str;
        List<String> out = new ArrayList<>();

        while(!copy.isEmpty()) {
            
            int hashIndex = copy.indexOf("#");
            int stringLenght = Integer.parseInt(copy.substring(0, hashIndex));
            copy = copy.substring(hashIndex + 1);

            String substring = copy.substring(0, stringLenght);
            out.addLast(substring);
            copy = copy.substring(stringLenght);
        }

        return out;
    }
}
