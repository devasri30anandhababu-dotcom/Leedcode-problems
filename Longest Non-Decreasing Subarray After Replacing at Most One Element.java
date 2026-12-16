class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int pref[] = new int[n];
        int suff[] = new int[n];

        pref[0] = 1;
        for(int i=1;i<n;i++){
            if(nums[i-1] <= nums[i]) pref[i] = pref[i-1] + 1;
            else pref[i] = 1;
        }

        suff[n-1] = 1;
        for(int i=n-2;i>=0;i--){
            if(nums[i] <= nums[i+1]) suff[i] = suff[i+1] + 1;
            else suff[i] = 1;
        }

        int res = 0;
        for(int i=0;i<n;i++){
            if(pref[i] >= res) res = pref[i] + 1;
        }

        for(int i=1;i<n-1;i++){
            if(nums[i-1] <= nums[i+1]){
                res = Math.max(res, pref[i-1]+1+suff[i+1]);
            }
        }

        return res > n ? n : res;
    }
}
