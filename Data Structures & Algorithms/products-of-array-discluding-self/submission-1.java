class Solution {

    public int[] productExceptSelf(int[] nums) {
        
        int[] out = new int[nums.length];
        int[] pref = new int[nums.length];
        int[] postf = new int[nums.length];

        int product = 1;
        for (int i = 0; i < nums.length; i++) {
            pref[i] = product;
            product *= nums[i];
        }

        product = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            postf[i] = product;
            product *= nums[i];
        }
        
        for (int i = 0; i < nums.length; i++) {
            out[i] = pref[i] * postf[i];
        }

        return out;
    }
}  
