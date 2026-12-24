class Solution {
    List<String> ans = new ArrayList<>();

    public void f(int idx, int oc, int cc, int n, char[] ar) {
        if (idx == 2 * n) {
            ans.add(new String(ar));
            return;
        }

        if (oc < n) {
            ar[idx] = '(';
            f(idx + 1, oc + 1, cc, n, ar);
        }

        if (cc < oc) {
            ar[idx] = ')';
            f(idx + 1, oc, cc + 1, n, ar);
        }
    }

    public List<String> generateParenthesis(int n) {
        char[] ar = new char[2 * n];
        f(0, 0, 0, n, ar);
        return ans;
    }
}