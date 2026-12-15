class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> out = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {

            //if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            //if (nums[i] + nums[i + 1] + nums[i + 2] > 0) break;
            //if (nums[i] + nums[n - 1] + nums[n - 2] < 0) continue;

            int target = -nums[i];
            int left = i + 1, right = n - 1;

            while (left < right) {

                int sum = nums[left] + nums[right];

                if (sum > target) right--;
                else if (sum < target) left++;
                else {
                    out.addLast(List.of(new Integer[]{nums[i], nums[left], nums[right]}));

                    int used = nums[left];
                    while (left < right && nums[left] == used) left++;
                }
            }
        }

        return out;
    }
}