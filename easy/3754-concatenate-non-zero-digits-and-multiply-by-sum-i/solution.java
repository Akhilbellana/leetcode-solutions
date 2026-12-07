class Solution {
    public long sumAndMultiply(int n) {
        int sum = 0;
        int num = n;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        String s = "";
        StringBuilder sb = new StringBuilder(String.valueOf(n));
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) != '0') {
                s += sb.charAt(i);
            }
        }
        if (s.isEmpty()) {
            return 0;
        }
        Long x = Long.parseLong(s);
        return x * sum;

    }

}