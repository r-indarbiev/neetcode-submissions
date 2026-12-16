class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] out = new int[nums.length];
        int tmp = 1;

        for (int i = 0; i < nums.length; i++) {
            out[i] = tmp;
            tmp *= nums[i];
        }

        tmp = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            out[i] *= tmp;
            tmp *= nums[i];
        }
        
        return out;
    }
}  
