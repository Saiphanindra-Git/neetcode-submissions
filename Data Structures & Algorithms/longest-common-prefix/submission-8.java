class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        StringBuffer sb=new StringBuffer();
        char[] s1=strs[0].toCharArray();
        char[] s2=strs[strs.length-1].toCharArray();
        int i=0;
        int maxi=Math.min(s1.length, s2.length);
        while(i<maxi){
            if(s1[i]==s2[i]){
                sb.append(s1[i]);
                i++;
            }
            else{
                break;
            }
        }
        return sb.toString();
    }
}