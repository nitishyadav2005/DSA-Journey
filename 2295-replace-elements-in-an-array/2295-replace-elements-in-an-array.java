class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        for(int i = 0; i < op.length; i++){
            int oldVal = op[i][0];
            int newVal = op[i][1];

            int index = map.get(oldVal);

            nums[index] = newVal;

            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;
    }
}