class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> map = new HashMap<>();
        int n = limits.length;
        int result = 0;

        for(int i = 0; i < n; i++) {
            map.put(chars.charAt(i), limits[i]);
        }

        for(char ch : word.toCharArray()) {
            if(map.containsKey(ch) && map.get(ch) > 0) {
                result++;
                map.put(ch, map.get(ch) - 1);
            }
        }

        return result;
    }
}