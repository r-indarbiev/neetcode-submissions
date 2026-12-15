class Solution {
           public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> out = new ArrayList<>();
        HashSet<HashSet<Integer>> existent = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            int twoNumTarget = -nums[i];
            HashSet<Integer> seenNums = new HashSet<>();

            for (int j = i + 1; j < nums.length; j++) {

                int singleNumTarget = twoNumTarget - nums[j];

                if (seenNums.contains(singleNumTarget)) {
                    List<Integer> add = new ArrayList<>();

                    add.addLast(nums[i]);
                    add.addLast(singleNumTarget);
                    add.addLast(nums[j]);
                    
                    HashSet<Integer> triplet = new HashSet<>(add);

                    if (!existent.contains(triplet)) out.addLast(add);
                    existent.add(triplet);
                }
                seenNums.add(nums[j]);
            }
        }

        return out;
    }

}
