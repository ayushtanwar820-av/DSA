class Solution {
    public String decodeString(String s) {
        ArrayDeque<Integer> countStack = new ArrayDeque<>();
        ArrayDeque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder curr = new StringBuilder();
        int num = 0;

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(ch>='0' && ch<='9'){
                num = num*10 + (ch - '0');
            }
            else if(ch == '['){
                countStack.push(num);
                strStack.push(curr);

                curr = new StringBuilder();
                num = 0;
            }
            else if(ch>='a' && ch<='z'){
                curr.append(ch);
            }
            else{

                int repeatCount = countStack.pop();
                StringBuilder prev = strStack.pop();

                for(int j=1 ; j<=repeatCount ; j++){
                    prev.append(curr);
                }
                curr = prev;
            }
        }

        return curr.toString();
    }
}