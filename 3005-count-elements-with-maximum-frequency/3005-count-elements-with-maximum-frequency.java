class Solution {
    public int maxFrequencyElements(int[] nums) {
        int n = nums.length;
        int max = -1;
        for(int i=0; i<n; i++){
            max = Math.max(max, nums[i]);
        }
        int count[] = new int[max+1];
         max = -1;
        for(int i=0; i<n; i++){
            count[nums[i]]++;
            max = Math.max(max, count[nums[i]]);
        }
        int sum = 0;
        for(int i=1; i<count.length; i++){
            if(count[i] == max) sum+=max;
        }
        return sum;
    }
}