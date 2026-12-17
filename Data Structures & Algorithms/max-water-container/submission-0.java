class Solution {
    public int maxArea(int[] heights) {
        
        int l = 0, r = heights.length - 1;
        int volume = 0;

        while (l < r) {
            
            int lHeight = heights[l];
            int rHeight = heights[r];

            int newVolume = Math.min(lHeight, rHeight) * (r - l);
            volume = Math.max(newVolume, volume);

            if (lHeight < rHeight) l++;
            else if (rHeight < lHeight) r--;
            else {
                l++;
                r--;
            }
        }

        return volume;
    }
}
