class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long pair1 = Math.abs((long) nums[0] * nums[1]);
        long pair2 = Math.abs((long) nums[n - 1] * nums[n - 2]);
        long pair3 = Math.abs((long) nums[0] * nums[n - 1]);

        long maxPair = Math.max(pair1, Math.max(pair2, pair3));

        return maxPair * 100000L;
    }
}
