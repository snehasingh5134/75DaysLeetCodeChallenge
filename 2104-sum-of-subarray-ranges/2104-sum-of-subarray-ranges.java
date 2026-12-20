class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i = 0; i < n - 1; i++){
            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;
            for(int j = i; j < n; j++){
                if(min > nums[j]) min = nums[j];
                if(max < nums[j]) max = nums[j];
                ans += max - min;
            }
        }
        return ans;
    }
}