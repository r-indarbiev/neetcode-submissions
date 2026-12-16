class Solution {
    public boolean isPalindrome(String s) {

        String s1 = s.toLowerCase();

        int start = 0;
        int end = s1.length() - 1;

        while (start < end) {

            if (!isAlphanumeric(s1.charAt(start))) {
                start++;
                continue;
            }
            if (!isAlphanumeric(s1.charAt(end))) {
                end--;
                continue;
            }
            if (s1.charAt(start) != s1.charAt(end)) return false;

            start++;
            end--;
        }

        return true;
    }

    private boolean isAlphanumeric (char c) {
        return ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'));
    }
}
