class Solution {
    public int maxArea(int[] heights) {

        int l = 0;
        int r = heights.length - 1;
        int maxArea = (r - l) * Math.min(heights[l], heights[r]);

        do {
            int area = (r - l) * Math.min(heights[l], heights[r]);
            maxArea = Math.max(area, maxArea);

            if (heights[l] < heights[r]) l++;
            else r--;
        } while (l < r);
        
        return maxArea;
    }
}
