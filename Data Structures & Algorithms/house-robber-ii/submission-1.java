class Solution {
    public int rob(int[] nums) {

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        if(nums.length == 1) return nums[0];
        if(nums.length == 2) return Math.max(nums[1], nums[0]);
        boolean isFirstSelected = false;

        int res1 = robOne(nums, 0, nums.length - 2);
        int res2 = robOne(nums, 1, nums.length - 1);
        System.out.println(res1 + " " + res2);
        return Math.max(robOne(nums, 0, nums.length - 2), robOne(nums, 1, nums.length - 1));

        
    }

    public int robOne(int[] nums, int start, int end) {
        int len = end - start + 1;
        int[] dp = new int[len];
        dp[0] = nums[start];
        dp[1] = Math.max(nums[start], nums[start+1]);
        for(int i = start+2 ; i <= end; i++) { 
            dp[i-start] = Math.max(dp[i-start-2]+nums[i], dp[i-start-1]);   
        }
        return dp[len - 1] ;

    }
}
