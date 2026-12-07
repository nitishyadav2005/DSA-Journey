class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '#'){
                if(!st.isEmpty()) st.pop();
            } else{
                st.push(s.charAt(i));
            }
        }
        while(st.size() != 0){
            sb1.append(st.pop());
        }
        for(int i=0; i<t.length(); i++){
            if(t.charAt(i) == '#'){
                if(!st.isEmpty()) st.pop();
            } else{
                st.push(t.charAt(i));
            }
        }
        while(st.size() != 0){
            sb2.append(st.pop());
        }
        return sb1.toString().equals(sb2.toString());
    }
}