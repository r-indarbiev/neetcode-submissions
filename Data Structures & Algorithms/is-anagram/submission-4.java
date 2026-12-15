class Solution {
    
    public boolean isAnagram(String s, String t) {

        int stringLength = s.length();
        if (t.length() != stringLength) return false;
        
        int[] count = new int[26];

        for (int i = 0; i < stringLength; i++) {

            char cs = s.charAt(i);
            char ct = t.charAt(i);

            count[cs - 'a']++;
            count[ct - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) return false;
        }

        return true;
    }
}
