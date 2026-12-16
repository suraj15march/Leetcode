class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i] = length of longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
            ans = Math.max(ans, left[i]);
        }

        // right[i] = length of longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Baseline: take any non-decreasing run and extend by at most 1 element
        ans = Math.min(n, ans + 1);

        // Try replacing each element nums[i] as a bridge/pivot
        for (int i = 0; i < n; i++) {
            int prevLen = (i > 0) ? left[i - 1] : 0;
            int nextLen = (i + 1 < n) ? right[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                // nums[i] can take a value in [nums[i-1], nums[i+1]] and glue both runs
                ans = Math.max(ans, prevLen + 1 + nextLen);
            } else {
                // Either at a boundary or neighbors conflict: attach nums[i] to the better side
                ans = Math.max(ans, Math.max(prevLen, nextLen) + 1);
            }
        }

        return ans;
    }
}