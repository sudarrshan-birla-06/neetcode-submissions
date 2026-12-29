class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> mp = new HashMap<>();
        for(char c:s.toCharArray()){
            mp.computeIfPresent(c, (k, v) -> v+1);
            mp.computeIfAbsent(c, k -> 1);
        }
        for(char c:t.toCharArray()){
            if(!mp.containsKey(c)){
                return false;
            }
            mp.computeIfPresent(c, (k, v) -> v-1);
            if(mp.get(c) == 0){
                mp.remove(c);
            }

        }
        return true;
    }
}
