class Solution {
    public int findLucky(int[] arr) {
        int n = arr.length;
        int max = -1;
        for(int i=0; i<n; i++){
            max = Math.max(arr[i], max);
        }
        int count[] = new int[max+1];
        for(int i=0; i<n; i++){
            count[arr[i]]++;
        }
        int larNum = -1;
        for(int i=1; i<count.length; i++){
            if(count[i] == i){
                larNum = Math.max(larNum, i);
            }
        }
        return larNum;
    }
}