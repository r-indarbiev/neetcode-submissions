class Solution {

    public boolean hasDuplicate(int[] nums) {
        
       HashSet<Integer> o = new HashSet<Integer>();

        for (int i = 0; i < nums.length; i++) {
            if (o.contains(nums[i])) return true;
            o.add(nums[i]);
        }

        return false;
    }
}
