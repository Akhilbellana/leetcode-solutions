class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        String best = "";
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : licensePlate.toCharArray()) {
            if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
                map.put(Character.toLowerCase(ch), map.getOrDefault(Character.toLowerCase(ch), 0) + 1);
            }
        }
        boolean valid = false;
        for (String s : words) {
            Map<Character, Integer> temp = new HashMap<>(map);
            for (char ch : s.toCharArray()) {
                if (temp.containsKey(Character.toLowerCase(ch))) {
                    temp.put(Character.toLowerCase(ch), temp.get(Character.toLowerCase(ch)) - 1);
                    if (temp.get(Character.toLowerCase(ch)) == 0) {
                        temp.remove(Character.toLowerCase(ch));
                    }
                }

            }
            if (temp.isEmpty()) {
                if (valid) {
                    if (s.length() < best.length()) {
                        best = s;
                    }
                } else {
                    best = s;
                    valid = true;
                }
            }
        }
        return best;

    }
}