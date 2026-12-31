class Solution {

    Map<String, Boolean> dp = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        int num = 0;

        for (int k = i; k < s1.length() && k < i + 3; k++) {

            char ch = s1.charAt(k);

            if (!Character.isDigit(ch)) break;

            num = num * 10 + (ch - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                dp.put(key, true);
                return true;
            }
        }

        num = 0;

        for (int k = j; k < s2.length() && k < j + 3; k++) {

            char ch = s2.charAt(k);

            if (!Character.isDigit(ch)) break;

            num = num * 10 + (ch - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                dp.put(key, true);
                return true;
            }
        }

        if (diff == 0) {

            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        else if (diff > 0) {

            if (j < s2.length()
                    && Character.isLetter(s2.charAt(j))) {

                if (dfs(s1, s2, i, j + 1, diff - 1)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        else {

            if (i < s1.length()
                    && Character.isLetter(s1.charAt(i))) {

                if (dfs(s1, s2, i + 1, j, diff + 1)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        dp.put(key, false);
        return false;
    }
}