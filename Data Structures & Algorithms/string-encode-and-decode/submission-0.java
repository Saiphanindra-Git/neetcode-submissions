class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String i : strs){
            sb.append(i.length()).append('#').append(i);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        ArrayList<String> li=new ArrayList<>();
        int i=0;
        while(i < str.length()){
            int j=i;
            while(str.charAt(j) != '#'){
                j++;
            }
            int len=Integer.parseInt(str.substring(i, j));
            i=j+1;
            j=len+i;
            li.add(str.substring(i,j));
            i=j;
        }
        return li;
    }
}
