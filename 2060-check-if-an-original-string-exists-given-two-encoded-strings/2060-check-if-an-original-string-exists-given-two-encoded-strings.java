class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[s1.length() + 1][s2.length() + 1][2000];
        return dfs(0, 0, 0, s1.toCharArray(), s2.toCharArray(), memo);
    }

    private boolean dfs(int i, int j, int diff, char[] s1, char[] s2, Boolean[][][] memo) {
        if (i == s1.length && j == s2.length) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        if (i < s1.length && Character.isDigit(s1[i])) {
            int val = 0;
            for (int k = i; k < s1.length && Character.isDigit(s1[k]); k++) {
                val = val * 10 + (s1[k] - '0');
                if (dfs(k + 1, j, diff + val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (j < s2.length && Character.isDigit(s2[j])) {
            int val = 0;
            for (int k = j; k < s2.length && Character.isDigit(s2[k]); k++) {
                val = val * 10 + (s2[k] - '0');
                if (dfs(i, k + 1, diff - val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (diff > 0) {
            if (j < s2.length && dfs(i, j + 1, diff - 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else if (diff < 0) {
            if (i < s1.length && dfs(i + 1, j, diff + 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else {
            if (i < s1.length && j < s2.length && s1[i] == s2[j] && dfs(i + 1, j + 1, 0, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}