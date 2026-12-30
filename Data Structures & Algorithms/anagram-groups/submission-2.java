class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> mp = new HashMap<>();
        for(String str: strs){
            char[] charArray = new char[26];
            for(char ch : str.toCharArray()){
                charArray[ch - 'a']++;
            }
            String s = new String(charArray);
            mp.computeIfAbsent(s, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(mp.values());
    }
}
