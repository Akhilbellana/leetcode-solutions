class Solution {
    public int minDeletion(String s, int k) {
        int res = 0;
        int[] a = new int[26];
        for (char ch : s.toCharArray()) {
            a[ch - 'a']++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for (int i : a) {
            list.add(i);
        }
        Collections.sort(list);
        int distinct = list.size() - k;
        for (int i = 0; i < distinct; i++) {
            res += list.get(i);
        }
        return res;

    }
}