class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int ans = Integer.MIN_VALUE;
        int sum = 0;

        for(int i=0; i<n; i++){
            // if(sum<nums[i]) sum = nums[i];
            // else sum += nums[i];
            if(sum<0) sum = 0;
            sum += nums[i];
            ans = Math.max(ans, sum);
        }

        return ans;

        // for(int i=0; i<n; i++){
        //     int sum = 0;
        //     for(int j=i; j<n; j++){
        //         sum += nums[j];
        //         ans = Math.max(ans, sum);
        //     }
        // }
        // return ans;
    }
}