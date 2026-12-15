class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> allNums = new HashSet<>();

        for (int num : nums) allNums.add(num);

        int maxSeq = 0;

        for (int num : allNums) {

            if (allNums.contains(num - 1)) continue;

            int curSeq = 1;

            int curNum = num + 1;
            while(allNums.contains(curNum)) {
                curNum++;
                curSeq++;
            }

            if (curSeq > maxSeq) maxSeq = curSeq;
        }

        return maxSeq;
    }
}
