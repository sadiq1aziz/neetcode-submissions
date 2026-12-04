class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int globalMax = nums[0];

        for (int i = 1; i < nums.length; i++){
            int curMinProd = minProd*nums[i];
            int curMaxProd = maxProd*nums[i];

            maxProd = Math.max(nums[i], Math.max(curMinProd, curMaxProd));
            minProd = Math.min(nums[i], Math.min(curMinProd, curMaxProd)); 
            globalMax = Math.max(globalMax, maxProd);
        }
        return globalMax;
    }
}
