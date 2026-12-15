class Solution {

    public int[] topKFrequent(int[] nums, int k) {

        int[] out = new int[k];

        HashMap<Integer, Integer> occurances = new HashMap<>();

        for (int key : nums) {

            int value = occurances.getOrDefault(key, 0) + 1;

            occurances.put(key, value);
        }

        LinkedList<Integer>[] occToNum = new LinkedList[nums.length + 1];

        for (int i = 0; i < occToNum.length; i++) {
            occToNum[i] = new LinkedList<Integer>();
        }

        for (Map.Entry<Integer, Integer> entry : occurances.entrySet()) {
            
            int index = entry.getValue();
            occToNum[index].add(entry.getKey());
        }

        int index = nums.length;

        while(k > 0) {
            if(occToNum[index].isEmpty()) {
                index--; 
                continue;
            } else {
                out[k - 1] = occToNum[index].removeFirst();
                k--;
            }
        }

        return out;
    }
}
