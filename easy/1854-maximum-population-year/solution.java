class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] prefix = new int[2051];
        int[] diff = new int[2051];
        for (int i = 0; i < logs.length; i++) {
            int b = logs[i][0];
            int d = logs[i][1];
            diff[b]++;
            if (d + 1 < diff.length) {
                diff[d]--;
            }
        }
        int res = 1950;
        prefix[1950] = diff[1950];
        int max = prefix[1950];
        for (int i = 1951; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + diff[i];
            if (prefix[i] > max) {
                max = prefix[i];
                res = i;
            }
        }
        return res;

    }
}