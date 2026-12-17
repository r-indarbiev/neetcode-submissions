class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> out = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2;) {      
            int cur = nums[i];     
            int target = -cur;

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {

                int sum = nums[l] + nums[r];

                if (sum == target) {
                    out.add(List.of(cur, nums[l], nums[r]));
                    while (l < r && (sum = nums[l] + nums[r]) == target) r--;
                }
                if (sum < target) l++;
                else r--;
            }

            int xd = i + 1;
            while (xd < nums.length && nums[xd] == cur) xd++;
            i = xd;
        }

        return out;
    }
}
