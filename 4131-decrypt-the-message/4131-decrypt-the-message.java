class Solution {
    public String decryptMessage(String s) {
        int n = s.length();
        String[] tokens = s.split(" ");
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            int hashIndex = token.indexOf('#');

            String word = token.substring(0, hashIndex);
            long key = Long.parseLong(token.substring(hashIndex + 1));
            int shift = (int) (key % 26);

            for(char c : word.toCharArray()) {
                char decoded = (char) ('a' + (c - 'a' - shift + 26) % 26);
                result.append(decoded);
            }

            if(i < tokens.length - 1) result.append(' ');
        }

        return result.toString();
    }
}