class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> out = new ArrayList<>();
        HashMap<Integer, List<String>> groups = new HashMap<>();

        for (String str : strs) {

            int[] chars = new int[26];

            for (int i = 0; i < str.length(); i++) {
                chars[str.charAt(i) - 'a']++;
            }

            int hashCode = Arrays.hashCode(chars);
            List<String> equals = groups.getOrDefault(hashCode, new ArrayList<String>());
            equals.addLast(str);

            groups.put(hashCode, equals);
        }

        for (List<String> anograms : groups.values()) {
            out.addLast(anograms);
        }

        return out;
    }

}
