class Solution {
    public int countKeyChanges(String s) {
        int n = s.length();
        String str = s.toLowerCase();
        int key = 0;

        for(int i = 1; i < n; i++) {
            if(str.charAt(i - 1) - '0' != str.charAt(i) - '0') key++;
        }

        return key;
    }
}