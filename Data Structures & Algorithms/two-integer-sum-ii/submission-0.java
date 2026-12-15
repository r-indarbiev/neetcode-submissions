class Solution {
    public int[] twoSum(int[] numbers, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int[] out = new int[]{-1, -1};

        for (int i = 0; i < numbers.length; i++) {

            int number = numbers[i];

            Integer wantedIndex = map.get(target - number);
            if (wantedIndex != null) {
                out[0] = wantedIndex;
                out[1] = i + 1;
                return out;
            }

            map.putIfAbsent(number, i + 1);
        }

        return null;
    }
}    
