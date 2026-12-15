class Solution {

    public int[] productExceptSelf(int[] nums) {
        
        int[] out = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            out[i] = 1;
        }

        for (int i = 0; i < nums.length; i++) {

            for (int j = 1; j < nums.length; j++) {
                out[(i + j) % nums.length] *= nums[i];
            }
        }
        
        return out;
    }
}  
