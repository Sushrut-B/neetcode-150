class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxLen = 0;
        int maxFreq = 0;
        int l = 0 , r = 0;
        int[] map = new int[26];
        while(r<n){
            map[s.charAt(r)-'A']++;
            maxFreq = Math.max(maxFreq , map[s.charAt(r)-'A']);
            int changes = (r-l+1) - maxFreq;
            if(changes > k){
                map[s.charAt(l) - 'A']--;
                l++;
            }

            maxLen = Math.max(r-l+1,maxLen);
            r++;
        }   
        return maxLen;
    }
}