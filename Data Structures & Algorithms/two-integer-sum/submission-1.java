class Solution {

    public int[] twoSum(int[] nums, int target) {

        
        HashMap<Integer, Integer> set = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];
            int wanted = target - nums[i];

            if (set.containsKey(wanted)) {
                return new int[]{set.get(wanted), i};
            } 

            set.put(num, i);
        }

        return null;
    }
}
