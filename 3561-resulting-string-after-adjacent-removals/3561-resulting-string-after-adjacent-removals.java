class Solution {
    public boolean poss(char a, char b){
        int delta = Math.abs(a-b);
        return (delta==1 || delta==25);
    }
    public String resultingString(String s) {
        if(s == null || s.length() == 0) return "";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && poss(st.peek(),ch)) st.pop();
            else st.push(ch);
        }
        StringBuilder res = new StringBuilder();
        for(char ch : st) res.append(ch);
        return res.toString();
    }
}