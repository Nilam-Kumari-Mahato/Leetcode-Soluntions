class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0;
        int res = 0;
        int sum = 0;

        for(int high = 0; high < nums.length; high++) {

            sum += nums[high];

            while(sum >= target) {
                int len = high - low + 1;

                if(res == 0 || len < res) {
                    res = len;
                }

                sum -= nums[low];
                low++;
            }
        }

        return res;
    }
}