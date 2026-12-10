class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        int[] res = nums.clone();
        for (int i = 0; i < operations.length; i++) {
            if (map.containsKey(operations[i][0])) {
                res[map.get(operations[i][0])] = operations[i][1];
                int index = map.get(operations[i][0]);
                map.remove(operations[i][0]);
                map.put(operations[i][1], index);
            }

        }
        return res;

    }
}