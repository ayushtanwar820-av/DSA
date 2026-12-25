class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans = 0;
        int n = heights.length;

        int[] nSE = nextSmallerElement(heights);
        int[] pSE = prevSmallerElement(heights);

        for(int i=0 ; i<n ; i++){
            int width = nSE[i] - pSE[i] - 1;
            int area = heights[i]*width;

            if(ans < area){
                ans = area;
            }
        }

        return ans;
    }

    public int[] nextSmallerElement(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[n];

        for(int i=n-1 ; i>=0 ; i--){
            while(!stack.isEmpty() && (heights[stack.peek()] >= heights[i])){
                stack.pop();
            }

            if(stack.isEmpty()){
                result[i] = n;
            }
            else{
                result[i] = stack.peek();
            }
            stack.push(i);
        }

        return result;
    }
    
    public int[] prevSmallerElement(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[n];

        for(int i=0 ; i<n ; i++){
            while(!stack.isEmpty() && (heights[stack.peek()] >= heights[i])){
                stack.pop();
            }

            if(stack.isEmpty()){
                result[i] = -1;
            }
            else{
                result[i] = stack.peek();
            }
            stack.push(i);
        }

        return result;
    }
}