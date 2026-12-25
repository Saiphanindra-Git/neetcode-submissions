class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        int n=nums.length;
        for(int num : nums){
            
                map.put(num, map.getOrDefault(num, 0)+1);               
        }
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            if(e.getValue() > n / 2)
            {
                return e.getKey();
            }
        }
        return -1;
    }
}