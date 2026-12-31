class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int product = 1, productOfWithoutZeros = 1, count = 0;
        for(int num : nums) {
            product *= num;
            if(num == 0){
                count++;
                continue;
            }
            productOfWithoutZeros *= num;
        }
        if(count > 1) {
            return result;
        }
        for(int i = 0; i < n; i++) {
            if(nums[i] == 0) {
                result[i] = productOfWithoutZeros;
                continue;
            }
            result[i] = product / nums[i];
        }
        return result;
    }
}  
