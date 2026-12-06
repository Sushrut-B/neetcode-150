class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxLen = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int l=0,r=0;

        while(r<n){
            map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
            if(map.size()>2){
                while(map.size()>2){
                    map.put(fruits[l],map.get(fruits[l])-1);
                    if(map.get(fruits[l]) == 0){
                        map.remove(fruits[l]);
                    }
                    l++;
                }
            }
            if(map.size()<=2){
                maxLen = Math.max(r-l+1,maxLen);
            }
            r++;
        }
        return maxLen;
    }
}