class StockSpanner {
    Deque<int[]> stack;
    public StockSpanner() {
        this.stack = new ArrayDeque<>(); 
        
    }
    
    public int next(int price) {
        int currSpan = 1;
        while(!stack.isEmpty()){
            int[] prev = stack.peek();
            int prevSpan = prev[1];
            int prevPrice =prev[0];
            if(prevPrice>price){
                // stack.push(new int[]{price,currSpan});
                break;
            }
            currSpan += prevSpan;
            stack.pop();
            
        }
        stack.push(new int[]{price,currSpan});
        return currSpan;
        
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */