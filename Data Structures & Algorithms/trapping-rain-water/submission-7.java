class Solution {
    public int trap(int[] height) {

        int max = 0;
        int l = 0;
        int r = height.length - 1;

        int lMax = 0, rMax = 0;

        while (l <= r) {
            
            lMax = Math.max(lMax, height[l]);
            rMax = Math.max(rMax, height[r]);
            int minHeight = Math.min(lMax, rMax);

            if (height[l] <= height[r]) {

                max += Math.max(0, minHeight - height[l]);
                l++;
            } else {

                max += Math.max(0, minHeight - height[r]);
                r--;
            }
        
        }

        return max;
    }
}
