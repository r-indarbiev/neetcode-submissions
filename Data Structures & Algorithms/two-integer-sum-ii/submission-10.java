class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int l = 0; 
        int r = numbers.length - 1;

        while (l < r) {

            int small = numbers[l];
            int big = numbers[r];

            if (small + big == target) break;
            if (small + big > target) r--;
            else l++;
        }


        return new int[]{l + 1, r + 1};
    }
}
