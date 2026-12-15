class Solution {

    public int[] twoSum(int[] nums, int target) {

        
        HashMap<Integer, Integer> set = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int wanted = target - nums[i];
            int index = set.getOrDefault(wanted, -1);

            if (index != -1) return new int[]{index, i};
            set.put(nums[i], i);
        }

        return null;
    }
}
