class Solution {
    public int calPoints(String[] operations) {
        int n = operations.length;
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for(int i=0 ; i<n ; i++){
            String str = operations[i];

            if(!stack.isEmpty() && str.equals("+")){
                int x = stack.pop();
                int y = 0;
                if(!stack.isEmpty()){
                    y = stack.peek();
                }

                stack.push(x);
                stack.push(x+y);
            }
            else if(!stack.isEmpty() && str.equals("D")){
                int x = stack.peek();
                stack.push(2*x);
            }
            else if(!stack.isEmpty() && str.equals("C")){
                stack.pop();
            }
            else{
                int x = Integer.valueOf(str);
                stack.push(x);
            }
        }

        int sum = 0;
        while(!stack.isEmpty()){
            sum += stack.pop();
        }

        return sum;
    }
}