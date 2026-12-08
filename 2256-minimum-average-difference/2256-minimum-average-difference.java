class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] temp = new long[n];
        temp[0] = nums[0];
        for (int i = 1; i < n; i++) {
            temp[i] = temp[i - 1] + nums[i];
        }

        long sum = temp[n - 1];
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long leftAvg = temp[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (sum - temp[i]) / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}