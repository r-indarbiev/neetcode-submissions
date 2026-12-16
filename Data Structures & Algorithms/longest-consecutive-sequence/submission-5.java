class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> occ = new HashSet<>();

        for (int num : nums) {
            occ.add(num);
        }

        int max = 0;

        for (int num : occ) {
            if (occ.contains(num - 1)) continue;

            int count = 1;
            int curNum = num + 1;
            while (occ.contains(curNum++)) {
                count++;
            }

            max = Math.max(count, max);
        }

        return max;
    }
}
