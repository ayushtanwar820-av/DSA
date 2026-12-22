class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> stack = new ArrayDeque<>();
        int n = num.length();

        if(n == k) return "0";

        for(int i=0 ; i<n ; i++){
            char ch = num.charAt(i);

            while(!stack.isEmpty() && (k > 0) && (stack.peek() > ch)){
                stack.pop();
                k--;
            }

            stack.push(ch);
        }

        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }

        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            ans.append(stack.pop());
        }


        ans = ans.reverse();
        while(!ans.isEmpty() && (ans.charAt(0) == '0')){
            ans.deleteCharAt(0);
        }

        if(ans.isEmpty()) return "0";
        return ans.toString();
    }
}