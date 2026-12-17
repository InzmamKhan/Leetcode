class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int maxLen = 0;
        for (int len : left) {
            maxLen = Math.max(maxLen, len);
        }

        maxLen = Math.max(maxLen, Math.min(n, right[1] + 1));
        maxLen = Math.max(maxLen, Math.min(n, left[n - 2] + 1));

        for (int i = 1; i < n - 1; i++) {
            maxLen = Math.max(maxLen, left[i - 1] + 1);
            maxLen = Math.max(maxLen, right[i + 1] + 1);

            long diffTotal = (long) nums[i + 1] - nums[i - 1];
            if (diffTotal % 2 == 0) {
                long d = diffTotal / 2;
                int l = 1;
                if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }
                int r = 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }
                maxLen = Math.max(maxLen, l + 1 + r);
            }
        }

        return maxLen;
    }
}