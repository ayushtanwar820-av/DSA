class Solution {
    public String simplifyPath(String path) {
        ArrayDeque<String> stack = new ArrayDeque<>();
        String[] parts = path.split("/");

        for(int i=0 ; i<parts.length ; i++){
            if(parts[i].equals("..") && !stack.isEmpty()){
                stack.pop();
            }
            else if(parts[i].equals("..") && stack.isEmpty()){
                continue;
            }
            else if(parts[i].isEmpty() || parts[i].equals(".")){
                continue;
            }
            else{
                stack.push(parts[i]);
            }
        }

        if(stack.isEmpty()) return "/";

        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            ans.append("/");
            ans.append(stack.removeLast());
        }

        return ans.toString();
    }
}