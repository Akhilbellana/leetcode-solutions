class Solution {
    public int minDeletion(String s, int k) {
        int res = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for (int value : map.values()) {
            list.add(value);
        }
        Collections.sort(list);
        int distinct = map.size() - k;
        if (distinct > 0) {
            for (int x : list) {
                res += x;
                distinct--;
                if (distinct == 0) {
                    return res;
                }
            }
        } else {
            return 0;
        }
        return -1;

    }
}