class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] a = new int[101];
        for (int i = 0; i < bulbs.size(); i++) {
            if (a[bulbs.get(i)] == 0) {
                a[bulbs.get(i)] = 1;
            } else {
                a[bulbs.get(i)] = 0;
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                res.add(i);
            }
        }
        Collections.sort(res);
        return res;

    }
}