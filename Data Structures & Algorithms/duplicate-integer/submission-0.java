class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet values = new HashSet<Integer>();
        int len = nums.length;
        
        for(int i=0;i<len;i++){
            if(values.contains(nums[i]) == true){
                return true;
            }
            values.add(nums[i]);
        }
        return false;
    }
}