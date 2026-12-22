class Solution {
    public String restoreString(String s, int[] ind) {
        char []arr = new char[ind.length];
        for(int i=0; i<s.length(); i++){
            int n = ind[i];
            arr[n] = s.charAt(i);
        }
        return new String(arr);
    }
}