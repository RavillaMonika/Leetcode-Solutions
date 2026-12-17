class Solution {
    public int longestSubarray(int[] nums) {
        int count=0;
        int length=0;
        int l = 0;
        int maxlen = 0;
        for(int r = 0; r<nums.length;r++){
            if(nums[r]==0){
                count++;
            }
             while(count>1){
                  if(nums[l]==0){
                       count--;
                    }
                    l++;
                }
            length = r-l;
            maxlen = Math.max(maxlen,length);
        }
        return maxlen;
    }
}