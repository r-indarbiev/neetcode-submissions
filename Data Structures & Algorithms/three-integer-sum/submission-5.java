class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> out = new ArrayList<>();
        HashSet<List<Integer>> exits = new HashSet<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 1;) {

            int nextI = i;

            int sum = -nums[i];
            HashSet<Integer> found = new HashSet<>();

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] == nums[nextI]) nextI = j;

                int needed = sum - nums[j];

                if (found.contains(needed)) {
                    List<Integer> triple = new ArrayList<>();

                    triple.addLast(nums[i]);
                    triple.addLast(needed);
                    triple.addLast(nums[j]);

                    if (exits.add(triple)) {
                        out.addLast(triple);
                    }
                }

                found.add(nums[j]);
            }
            i = nextI;
        }

        return out;
    }
}