class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length-1;
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<=n;j++)
            {
                if(nums[i]==nums[j]){
                    sum=Math.abs(i-j);
                    if(sum<=k){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}