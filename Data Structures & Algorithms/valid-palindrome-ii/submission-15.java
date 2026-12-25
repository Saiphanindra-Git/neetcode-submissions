class Solution {
    public boolean validPalindrome(String s) {
        int st=0;
        int e=s.length()-1;
        while(st < e){
            if(s.charAt(st) != s.charAt(e)){
                return isPal(s, st+1,e) || isPal(s, st, e-1);
            }
            st++;
            e--;
        }
        return true;
    }
    private boolean isPal(String s,int st,int e){
        while(st < e){
        
        if(s.charAt(st) != s.charAt(e)){
            return false;
        }
        st++;
        e--;
        }
        return true;
    }
    
}
