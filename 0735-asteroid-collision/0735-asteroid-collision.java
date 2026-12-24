class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = asteroids.length;

        for(int i=0 ; i<n ; i++){
            int curr = asteroids[i];
            if(curr > 0){
                stack.push(curr);
            }
            else{
                if(stack.isEmpty()){
                    stack.push(curr);
                }
                else if(stack.peek() < 0){
                    stack.push(curr);
                }
                else{

                    boolean isAlive = true;

                    while(!stack.isEmpty() && isAlive && (stack.peek() > 0)){
                        int prev = stack.pop();

                        if(prev > -curr){
                            isAlive = false;
                            stack.push(prev);
                        }
                        else if(prev == -curr){
                            isAlive = false;
                        }
                    }

                    if(isAlive){
                        stack.push(curr);
                    }
                }
            }
        }

        int size = stack.size();
        int[] ans = new int[size];
        for(int i=size-1 ; i>=0 ; i--){
            ans[i] = stack.pop();
        }

        return ans;
    }
}