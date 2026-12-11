class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) return false;

        int[] pref = new int[m + 1];
        Arrays.fill(pref, n);
        pref[0] = -1;
        int j = 0;
        for (int i = 0; i < m; i++) {
            char c = s.charAt(i);
            while (j < n && t.charAt(j) != c) j++;
            if (j == n) break;
            pref[i + 1] = j;
            j++;
        }

        if (pref[m] < n) return true;

        int[] suff = new int[m + 1];
        Arrays.fill(suff, -1);
        suff[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (j >= 0 && t.charAt(j) != c) j--;
            if (j < 0) break;
            suff[i] = j;
            j--;
        }

        for (int i = 0; i < m; i++) {
            int left = pref[i];
            int right = suff[i + 1];
            if (left < n && right > -1 && left + 1 < right) {
                return true;
            }
        }
        return false;
    }
}