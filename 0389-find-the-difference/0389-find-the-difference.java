class Solution {
    public char findTheDifference(String s, String t) {
        char[] arrS = s.toCharArray();
        char[] arrT = t.toCharArray();
        Arrays.sort(arrS);
        Arrays.sort(arrT);
        int i=0, j=0;
        while(i<arrS.length){
            if(arrS[i] != arrT[j]){
                char ch = arrT[j];
                return ch;
            }
            i++;
            j++;
        }
        return arrT[j];
    }
}