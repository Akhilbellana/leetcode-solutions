class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix = new long[nums.length];
        long[] suffix = new long[nums.length];
        prefix[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        suffix[nums.length - 1] = 0;
        for (int i = nums.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i + 1];
        }
        long minavg = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            long leftavg = (prefix[i] / (i + 1));
            long rightavg = 0;
            if (!(i == nums.length - 1)) {
                rightavg = (suffix[i] / (nums.length - i - 1));
            }
            long diff = Math.abs(leftavg - rightavg);
            if (diff < minavg) {
                minavg = diff;
                ans = i;
            }
        }
        return ans;

    }
}