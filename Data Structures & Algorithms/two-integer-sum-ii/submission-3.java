class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int j=0;
        
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            int rem=target - numbers[i];

            if(map.containsKey(rem)){
                return new int[] {map.get(rem),i+1};
                
            }
            map.put(numbers[i],i+1);
            

        }
        return new int[] {};
    }
}
