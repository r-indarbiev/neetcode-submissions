class Solution {
public int[] twoSum(int[] numbers, int target) {

        int[] out = new int[2];

        int left = 0;
        int right = numbers.length - 1;
        int sum;

        do {
            sum = numbers[left] + numbers[right];

            if (sum > target) {
                right--;
            } else if (sum < target) left++;

        } while (sum != target);

        out[0] = ++left;
        out[1] = ++right;
        return out;
    }
}    
