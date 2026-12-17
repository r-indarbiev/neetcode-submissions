class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> out = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {     
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int l = i + 1, r = nums.length - 1;

            while (l < r) {

                int sum = nums[i] + nums[l] + nums[r];

                if (sum == 0) {
                    out.add(List.of(nums[i], nums[l], nums[r]));
                    while (l < r && (sum = nums[i] + nums[l] + nums[--r]) == 0);
                }
                if (sum < 0) l++;
                else r--;
            }
        }

        return out;
    }
}
