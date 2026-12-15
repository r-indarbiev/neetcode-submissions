class Solution {
public int[] twoSum(int[] numbers, int target) {

        int[] out = null;

        int left = 0;
        int right = numbers.length - 1;
        
        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                out = new int[]{++left, ++right};
                return out;
            }

            if (sum > target) {
                right--;
            } else left++;

        }

        return out;
    }
}    
