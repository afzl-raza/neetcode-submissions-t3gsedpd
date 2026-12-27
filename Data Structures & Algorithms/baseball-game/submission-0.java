class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(String ch:operations){
            if(ch.equals("+")){
                int f = stack.pop();
                int s = stack.pop();
                int res = f+s;
                stack.push(s);
                stack.push(f);
                stack.push(res);
            }
            else if(ch.equals("D")){
                stack.push(2*stack.peek());
            }
            else if (ch.equals("C")){
                stack.pop();
            }
            else{
                stack.push(Integer.parseInt(String.valueOf(ch)));
            }
        }
        int sum = 0;
        for(int num:stack){
            sum+= num;
        }
        return sum;
        
    }
}