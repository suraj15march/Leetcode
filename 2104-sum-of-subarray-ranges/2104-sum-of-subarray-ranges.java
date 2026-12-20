class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        long minSum = 0, maxSum = 0;
        for(int i=0; i<n; i++){
            int largest = nums[i];
            int smallest = nums[i];
            for(int j=i+1; j<n; j++){
                largest = Math.max(largest, nums[j]);
                smallest = Math.min(smallest, nums[j]);
                ans += largest-smallest;
            }
        }
        return ans;
    }
}