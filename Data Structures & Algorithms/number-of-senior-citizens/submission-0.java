class Solution {
    public int countSeniors(String[] details) {
        char con;
        int cnt=0;
        for(String s : details)
        {
            int one = s.charAt(11) - '0';
            int two = s.charAt(12) - '0';
            int sum = 10*one+two;
            if(sum > 60)
            {
                cnt++;
            }
        }
        return cnt;
    }
}