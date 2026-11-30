import java.math.BigInteger;
class Solution {
    public int maxLength(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            int prod = 1;
            int gcd = nums[i];
            int lcm = nums[i];
            for (int j = i; j < nums.length; j++) {
                prod *= nums[j];
                gcd = BigInteger.valueOf(gcd).gcd(BigInteger.valueOf(nums[j])).intValue();

                lcm = (lcm / BigInteger.valueOf(lcm).gcd(BigInteger.valueOf(nums[j])).intValue()) * nums[j];
                if (prod == lcm * gcd) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }
        return max;

    }
}