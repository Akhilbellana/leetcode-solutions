class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for (String st : words) {
            ans += st;
            if (ans.equals(s)) {
                return true;
            }
        }
        return false;
    }
}