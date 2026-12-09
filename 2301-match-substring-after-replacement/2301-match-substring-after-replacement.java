class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] dp = new boolean[128][128];

        for(int i = 0; i < 128; i++) {
            dp[i][i] = true;
        }

        for(char[] pair : mappings) {
            dp[pair[0]][pair[1]] = true;
        }

        int m = s.length();
        int n = sub.length();

        char[] sChar = s.toCharArray();
        char[] subChar = sub.toCharArray(); 

        for(int i = 0; i <= m - n; i++) {
            int j = 0;

            while(j < n && dp[subChar[j]][sChar[i + j]]) j++;

            if(j == n) return true;
        }
        
        return false;
    }
}