class Solution {
    
    public boolean isAnagram(String s, String t) {

        int stringLength = s.length();
        if (t.length() != stringLength) return false;
        
        HashMap<Character,Integer> tmps = new HashMap<>(26);
        HashMap<Character,Integer> tmpt = new HashMap<>(26);

        for (int i = 0; i < stringLength; i++) {

            char cs = s.charAt(i);
            char ct = t.charAt(i);

            tmps.put(cs, tmps.getOrDefault(cs, 0) + 1);
            tmpt.put(ct, tmpt.getOrDefault(ct, 0) + 1);
        }

        return tmps.equals(tmpt);
    }
}
