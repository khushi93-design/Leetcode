
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store all allowed mappings
        for (int i = 0; i < mappings.length; i++) {
            char oldChar = mappings[i][0];
            char newChar = mappings[i][1];

            map[oldChar][newChar] = true;
        }

        // Check every possible starting position
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            // Compare sub with the current window of s
            for (int j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
