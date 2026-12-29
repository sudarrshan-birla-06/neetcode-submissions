class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet values = new HashSet<Integer>();
        
        for(int num : nums){
            if(!values.add(num)){
                return true;
            }
        }
        return false;
    }
}