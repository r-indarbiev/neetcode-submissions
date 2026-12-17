class Solution {
    public int trap(int[] height) {

        int[] lHeights = new int[height.length];
        int[] rHeights = new int[height.length];

        for (int i = 1; i < height.length; i++) {
            lHeights[i] = Math.max(height[i - 1], lHeights[i - 1]);
        }

        for (int i = height.length - 2; i >= 0; i--) {
            rHeights[i] = Math.max(height[i + 1], rHeights[i + 1]);
        }

        int res = 0;

        for (int i = 0; i < height.length; i++) {

            int tmp = Math.min(lHeights[i], rHeights[i]);
            res += Math.max(tmp - height[i], 0);
        }

        return res;
    }
}
