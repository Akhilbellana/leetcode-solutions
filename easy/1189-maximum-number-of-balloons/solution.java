class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('b', 0);
        map.put('a', 0);
        map.put('l', 0);
        map.put('o', 0);
        map.put('n', 0);
        for (char ch : text.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
        }
        int ans = Integer.MAX_VALUE;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getKey() == 'b' || entry.getKey() == 'a' || entry.getKey() == 'n') {
                ans = Math.min(ans, entry.getValue());
            } else {
                ans = Math.min(ans, entry.getValue() / 2);
            }
        }

        return ans;
    }
}