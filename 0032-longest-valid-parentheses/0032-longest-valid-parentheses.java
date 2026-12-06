class Solution {
    public int longestValidParentheses(String s) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);

        int ans = 0;
        for(int i=0 ; i<s.length() ; i++){
            char c = s.charAt(i);
            if(c == '('){
                stack.push(i);
            }
            else{
                stack.pop();
                
                if(!stack.isEmpty()){
                    int len = i - stack.peek();
                    ans = Math.max(len, ans);
                }
                else{
                    stack.push(i);
                }
            }
        }

        return ans;
    }
}