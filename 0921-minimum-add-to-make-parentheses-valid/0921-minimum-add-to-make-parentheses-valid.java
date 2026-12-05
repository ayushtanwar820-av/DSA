class Solution {
    public int minAddToMakeValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(ch == '('){
                stack.push(ch);
            }
            else{
                if(!stack.isEmpty() && stack.peek() == '('){
                    stack.pop();
                }
                else{
                    stack.push('V');
                }
            }
        }

        return stack.size();
    }
}