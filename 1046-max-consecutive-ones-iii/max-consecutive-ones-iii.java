class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int l = 0 , r = 0 , zeroes = 0;
        int maxLen=0;
        while (r < n){
            if(nums[r] == 0){
                zeroes += 1;
            }
            if(zeroes > k){
                if(nums[l] == 0){
                    zeroes -= 1;
                }
                l+=1;
            }
            int len = r-l+1;
            maxLen = Math.max(len,maxLen);
            r++;
        }
        return maxLen;
    }
}