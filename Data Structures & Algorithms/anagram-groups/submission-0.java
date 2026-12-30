class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> mp = new HashMap<>();
        for(String str: strs){
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String s = new String(charArray);
            ArrayList<String> value = new ArrayList<>();
            if(mp.containsKey(s)){
                value = mp.get(s);
                mp.remove(s);
            }
            value.addLast(str);
            mp.put(s, value);
        }
        ArrayList<List<String>> ans = new ArrayList<>();
        mp.forEach((k, v) -> ans.addLast(v));
        return ans;
    }
}
