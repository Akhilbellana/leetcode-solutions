class Solution {
    public int strStr(String haystack, String needle) {
        int res = -1;

        for (int i = 0; i < haystack.length(); i++) {
            int j = 0;
            int len = 0;

            for (int k = i; k < haystack.length(); k++) {
                char ch = haystack.charAt(k);

                if (j < needle.length() && ch == needle.charAt(j)) {
                    j++;
                    len++;
                } else {
                    break;
                }

                if (len == needle.length()) {
                    return i;
                }
            }
        }

        return res;
    }
}