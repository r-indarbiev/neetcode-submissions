class Solution {
    public boolean isHappy(int n) {
        
        HashSet<Integer> seen = new HashSet<>();
        int k = n;

        while(k != 1) {
            k = digitSquare(k);
            if (seen.contains(k)) return false;
            seen.add(k);
        }

        return true;
    }

    public static int digitSquare(int n) {

        int sum = 0;
        while (n > 0) {
            
            int lastDigit = n % 10;
            sum += lastDigit * lastDigit;
            n /= 10;
        }

        return sum;
    }
}
