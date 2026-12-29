public class Solution {
    public int longestConsecutive(int[] nums) {
        int maxi = 0;
        Set<Integer> s = new HashSet<>();
        for (int num : nums) {
            s.add(num);
        }
        for (int num : s) {
            if(!s.contains(num-1)){
                int cnt=1;
                while(s.contains(num+cnt)){
                    cnt++;
                }
                maxi=Math.max(maxi, cnt);
            }
        }
        return maxi;
    }
}