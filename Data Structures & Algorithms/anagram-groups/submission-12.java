class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> out = new ArrayList<>();
        HashMap<String, List<String>> groups = new HashMap<>();


        for (String str : strs) {

            int[] chars = new int[26];

            for (int i = 0; i < str.length(); i++) {
                chars[str.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(chars);
            groups.putIfAbsent(key, new ArrayList<String>());
            groups.get(key).addLast(str);
        }

        return new ArrayList<>(groups.values());
    }

}
