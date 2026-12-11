class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int maxi = 0;
        int idx = 0;
        for(int i=0;i<n;i++)
            {
                if(nums[i]>maxi)
                {
                    maxi=nums[i];
                    idx=i;
                }
            }
        for(int i=0;i<n;i++)
            {
                if(i==idx)continue;
                if(2*nums[i] > maxi)return -1;
            }
        return idx;
    }
}