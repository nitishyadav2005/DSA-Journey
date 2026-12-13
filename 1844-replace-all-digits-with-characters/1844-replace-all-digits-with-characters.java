class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int i=1;
        while(i<s.length()){
            char ch = s.charAt(i-1);
            int num = s.charAt(i) - '0';
            sb.append(ch);
            sb.append((char)(ch + num));
            i+=2;
        }
        if(n%2 == 1) sb.append(s.charAt(n-1));
        return sb.toString();
    }
}