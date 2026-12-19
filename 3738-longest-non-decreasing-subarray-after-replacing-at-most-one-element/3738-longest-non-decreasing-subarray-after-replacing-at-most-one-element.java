class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int max = 1;
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for(int i = 1; i<n; i++){
            if(nums[i] >= nums[i-1]){
                left[i] = left[i-1] + 1;
                max = Math.max(max, left[i]);
            }
        }

        for(int j = n-2; j>=0; j--){
            if(nums[j+1] >= nums[j]){
                right[j] = right[j+1] + 1;
                max = Math.max(max, right[j]);
            }
        }

        int ans = Math.min(Arrays.stream(left).max().getAsInt() + 1, n);
        for(int k = 1; k<n-1; k++){
            if(nums[k-1] <= nums[k+1]){
                ans = Math.max(ans,left[k-1] + 1 + right[k+1]);
            }
        }
        return ans;


    }
}