class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        int[] prefix = new int[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0)
                continue;

            int min = Math.max(0, i - lights[i]);
            int max = Math.min(n - 1, i + lights[i]);
            diff[min]++;
            if (max + 1 < n) {
                diff[max + 1]--;
            }
        }

        int count = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            prefix[i] = sum > 0 ? 1 : 0;
        }
        for (int i = 0; i < n; i++) {
            if (prefix[i] == 0) {
                int bulb = Math.min(i + 1, n - 1);

                int min = Math.max(0, bulb - 1);
                int max = Math.min(n - 1, bulb + 1);

                for (int j = min; j <= max; j++) {
                    prefix[j] = 1;
                }

                count++;
                i = max;
            }
        }

        return count;
    }
}