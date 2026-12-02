class Solution {
    public int longestPalindromeSubseq(String s) {
        int memo[][] = new int[s.length() + 1][s.length() + 1];
        for(int[] row : memo) Arrays.fill(row, -1);

        return lps(s, 0, s.length() - 1, memo);
    }
    private int lps(String s, int start, int end, int[][] memo) {
        if(start > end) memo[start][end] = 0;
        if(start == end) memo[start][end] = 1;
        if(memo[start][end] != -1) return memo[start][end];
        else {
            if(s.charAt(start) == s.charAt(end)) {
                memo[start][end] = 2 + lps(s, start + 1, end - 1, memo);
            } else {
                memo[start][end] = Math.max(lps(s, start + 1, end, memo), lps(s, start, end - 1, memo));
            }
        }

        return memo[start][end];
    }
}