class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int low = 0 , high = n-1;
        int lb = -1, ub = -1;
        while(low <= high){
            int mid1 = (low+high)/2;
            if(nums[mid1] >= target){
                lb = mid1;
                high = mid1-1;
            }
            else{
                low = mid1+1;
            }
        }
        low = 0;
        high = n-1;
        while(low <= high){
            int mid2 = (low+high)/2;
            if(nums[mid2] > target){
                high = mid2-1;
            }
            else{
                ub = mid2;
                low = mid2+1;
            }
        }
        if(lb == -1 || nums[lb] != target){
            return new int[]{-1,-1};
        }
        return new int[]{lb,ub};
    }
}