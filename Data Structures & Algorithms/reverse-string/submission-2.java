class Solution {
    public void reverseString(char[] s) {
        rev(s,0,s.length-1);
    }
    void rev(char[] s,int i,int j){
        if(i >= j){
            return;
        }
        char temp=s[i];
        s[i]=s[j];
        s[j]=temp;
        i++;
        j--;
        rev(s,i,j);
    }
}