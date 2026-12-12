class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0;
        long rightSum = 0;
        for(int x : nums){
            rightSum += x;
        }
        int bestIndex = 0;
        long mini = Long.MAX_VALUE;
        for(int i =0; i<n; i++){
            leftSum += nums[i];
            rightSum -= nums[i];


            long leftAverage = leftSum / (i + 1);
            long rightAverage = (i == n-1) ? 0 : rightSum / (n-i-1);

            long diff = Math.abs(leftAverage - rightAverage);


            if(diff < mini){
                mini = Math.min(mini, diff);
                bestIndex = i;
            }


        }
        return bestIndex;
    }
}