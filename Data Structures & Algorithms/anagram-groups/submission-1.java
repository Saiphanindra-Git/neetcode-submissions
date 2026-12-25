class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> m=new HashMap<>();
        for(String c : strs){
            char[] arrS=c.toCharArray();
            Arrays.sort(arrS);
            String sorted=new String(arrS);
            if(!m.containsKey(sorted)){
                m.put(sorted, new ArrayList<>());
            }
            m.get(sorted).add(c);
        }
        return new ArrayList<>(m.values());
    }
}
