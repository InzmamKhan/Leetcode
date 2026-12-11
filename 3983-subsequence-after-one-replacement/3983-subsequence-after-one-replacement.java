class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        if (n == 0) {
            return true;
        }

        int[] pref = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i + 1] = j + 1;
                j++;
            } else {
                pref[i + 1] = m + 1;
            }
        }

        if (pref[n] <= m) {
            return true;
        }

        int[] suff = new int[n + 1];
        suff[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            if (pref[i] < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }
}