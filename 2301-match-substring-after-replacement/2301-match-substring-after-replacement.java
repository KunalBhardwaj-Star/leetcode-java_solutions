
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] can = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            can[i][i] = true;
        }

        for (char[] mapping : mappings) {
            can[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (!can[subChar][sChar]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
}
