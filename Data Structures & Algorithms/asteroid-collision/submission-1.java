class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Deque<Integer> stack = new ArrayDeque<>();
        // stack.push(asteroids[0]);
        for(int i=0; i<n; i++){
            int curr = asteroids[i];
            boolean currDestroyed = false;
                while(!stack.isEmpty() && stack.peek()>0 && curr<0){
                    int last = stack.peek();
                    if(Math.abs(last)<Math.abs(curr)){
                        stack.pop();
                        continue;
                    }
                    else if (Math.abs(last)==Math.abs(curr)){
                        stack.pop();
                        currDestroyed = true;
                        break;
                    }
                    else{
                        currDestroyed = true;
                        break;
                    }
                }
                if(currDestroyed==false) stack.push(curr);
            
        }
        int[] result = new int[stack.size()];
        int m = stack.size();
        for(int i=m-1; i>=0;i--){
            result[i] = stack.pop();
        }
        return result;
        
    }
}