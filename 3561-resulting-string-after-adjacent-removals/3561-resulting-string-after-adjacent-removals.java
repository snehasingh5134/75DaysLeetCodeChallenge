class Solution {
    public String resultingString(String s) {
        Stack<Character> q = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(!q.isEmpty()){
                char top = q.peek();
                if(Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25){
                    q.pop();
                }
                else q.push(ch);
            }
            else q.push(ch);
        }
        StringBuilder st = new StringBuilder();
        while(!q.isEmpty()){
            st.append(q.pop());
        }
        return st.reverse().toString();
    }
}