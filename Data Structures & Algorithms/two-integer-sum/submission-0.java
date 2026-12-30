class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, ArrayList<Integer>> mp = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int temp = target - nums[i];
            if(mp.containsKey(temp)){
                int[] ans = new int[2];
                ArrayList<Integer> index = mp.get(temp);
                if(index.get(0) < i){
                    ans[0] = index.get(0);
                    ans[1] = i;
                } else{
                    ans[0] = i;
                    ans[1] = index.get(0);
                }
                return ans;
            }
            if(!mp.containsKey(nums[i])){
                ArrayList<Integer> index = new ArrayList<>();
                index.addLast(i);
                mp.computeIfAbsent(nums[i], k -> index);
            }
            else{
                ArrayList<Integer> index = mp.get(nums[i]);
                index.addLast(i);
                mp.computeIfPresent(nums[i], (k, v) -> index);
            }
        }
        return null;
    }
}
