class Solution {
    public String simplifyPath(String path) {
        String[] splitPath = path.split("/");
        Deque<String> stack = new ArrayDeque<>();
        for(String dir:splitPath){
            if(dir.equals("") || dir.equals(".")){
                continue;
            }
            else if(dir.equals("..")){
                if(!stack.isEmpty()) stack.pop();
                
            }
            else{
                stack.push(dir);
            }
        }
        if(stack.isEmpty()){
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append("/");
            sb.append(stack.pollLast());

        }
        return sb.toString();
        
    }
}