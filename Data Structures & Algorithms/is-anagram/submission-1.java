class Solution {
    public boolean isAnagram(String s, String t) {
        
        HashMap<Character, Integer> countS = new HashMap<>();
        HashMap<Character, Integer> countT = new HashMap<>();

        char[] a = s.toCharArray();
        for (char key : a) {

            int value = countS.getOrDefault(key, 0) + 1;

            countS.put(key, value);
        }

        a = t.toCharArray();
        for (char key : a) {

            int value = countT.getOrDefault(key, 0) + 1;

            countT.put(key, value);
        }

        return countS.equals(countT);
    }
}
