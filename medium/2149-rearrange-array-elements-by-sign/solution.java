class Solution {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        for (int n : nums) {
            if (n > 0) {
                list1.add(n);
            } else {
                list2.add(n);
            }
        }
        int[] res = new int[nums.length];
        int idx1 = 0;
        int idx2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                res[i] = list1.get(idx1);
                idx1++;
            } else {
                res[i] = list2.get(idx2);
                idx2++;
            }
        }
        return res;

    }
}