class Solution {
    public int dominantIndex(int[] nums) {
        int idx = -1;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
                idx = i;
            }
        }
        boolean flag = true;
        for(int i=0; i<nums.length; i++){
            if(i == idx) continue;
            if(nums[i]*2 > max) flag = false;
        }
        if(flag == true) return idx;
        return -1;
    }
}