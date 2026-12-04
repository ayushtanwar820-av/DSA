class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(ch == 'c'){
                if(stack.size() < 2){
                    return false;
                }

                char top1 = stack.pop();
                char top2 = stack.pop();

                if(top1!='b' || top2!='a'){
                    return false;
                }
            }
            else{
                stack.push(ch);
            }
        }

        if(stack.isEmpty()) return true;
        return false;
    }
}