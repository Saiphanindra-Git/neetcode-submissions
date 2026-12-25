class Solution {
    public int[] sortArray(int[] nums) {
        qs(nums,0,nums.length-1);
        return nums;
    }
        public void qs(int[] nums, int s,int e){
            if(s>=e){
                return;
            }
        int n=nums.length-1;
        int L=nums[0];
        int H=nums[n];
        L=s;
        H=e;
        int p=nums[s+(e-s)/2];
        while(s<=e){
            while(nums[s]<p){
                s++;
            }
            while(nums[e]>p){
                e--;
            }
            if(s<=e){
                int t=nums[s];
                nums[s]=nums[e];
                nums[e]=t;
                s++;
                e--;
            }
        }
        qs(nums,L,e);
        qs(nums,s,H);
        }
        
    
}