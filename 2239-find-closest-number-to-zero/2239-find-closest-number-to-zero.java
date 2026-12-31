
class Solution {
    public int findClosestNumber(int[] nums) {
        int close = Math.abs(nums[0]);
        int ans = nums[0];

        for(int i = 1; i < nums.length; i++){
            int num = Math.abs(nums[i]);

            if(num < close){
                close = num;
                ans = nums[i];
            }
            else if(num == close && nums[i] > ans){
                ans = nums[i];
            }
        }
        return ans;
    }
}
