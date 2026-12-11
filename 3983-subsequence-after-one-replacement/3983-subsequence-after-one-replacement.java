



class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        // Match prefix from left
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            left[i] = j;
            if (j < m) {
                j++;
            }
        }

        // Match suffix from right
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            right[i] = j;
            if (j >= 0) {
                j--;
            }
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {

            int before = (i == 0) ? -1 : left[i - 1];

            int after = (i == n - 1) ? m : right[i + 1];

            if (before < m && after >= 0 &&
                after - before >= 2) {
                return true;
            }
        }

        return false;
    }
}
