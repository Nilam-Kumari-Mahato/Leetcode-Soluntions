class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg = Double.NEGATIVE_INFINITY;
        int left =0 ; 
        int right = k-1;
        for(int j =right ; j <nums.length ; j++){
            int sum =0;
            for(int i = left ; i<=right ; i++){
                sum = sum+nums[i];

            }

            double avg = (double) sum/k;
            if(avg > maxAvg){
                maxAvg = avg;
            }
            left++;
            right++;
        }

        return maxAvg;
    }
}