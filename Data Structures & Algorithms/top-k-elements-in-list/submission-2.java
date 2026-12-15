class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        List<Integer>[] freq = new ArrayList[nums.length + 1];
        HashMap<Integer, Integer> numToOccs = new HashMap<>();

        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }
        for (int num : nums) {
            numToOccs.put(num, numToOccs.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : numToOccs.entrySet()) {

            freq[entry.getValue()].add(entry.getKey());
        }

        int[] out = new int[k];
        int i = 0;
        int index = freq.length - 1;

        while (i < k) {

            if(freq[index].isEmpty()) {
                index--;
                continue;
            }

            out[i++] = freq[index].removeLast();
        }

        return out;
    }
}
