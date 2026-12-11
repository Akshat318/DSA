class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n == 0) {
            return true;
        }
        if (n > m) {
            return false;
        }

        int[] pref = new int[n];
        for (int i = 0; i < n; i++) {
            pref[i] = -1;
        }

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                break;
            }
            pref[i] = j;
            j++;
        }

        if (pref[n - 1] != -1) {
            return true;
        }

        int[] suff = new int[n];
        for (int i = 0; i < n; i++) {
            suff[i] = m;
        }

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            suff[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            boolean validLeft = (i == 0) || (left != -1);
            boolean validRight = (i == n - 1) || (right != m);

            if (validLeft && validRight && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
