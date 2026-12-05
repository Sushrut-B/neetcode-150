class Solution {
    public int numSubarraysWithSum(int[] nums, int k) {
        int n = nums.length;
        int cnt = 0;
        int sum = 0 ;

        HashMap<Integer , Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0; i < n ; i++){
            sum += nums[i];
            int rem = sum-k;
            if(map.containsKey(rem)){
                cnt+=map.get(rem);
            }
            map.put(sum,map.getOrDefault(sum,0) + 1);
        }
        return cnt;
    }
}