class Solution {
    public int secondHighest(String s) {
        int fl = -1;
        int sl = -1;
        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                if (ch - '0' > fl) {
                    sl = fl;
                    fl = ch - '0';
                } else if (ch - '0' < fl && ch - '0' > sl) {
                    sl = ch - '0';
                }
            }
        }
        return sl;

    }
}