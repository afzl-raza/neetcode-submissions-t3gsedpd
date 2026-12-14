class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        List<int[]> cars = new ArrayList<>();
        for(int i = 0;i<n;i++){
            cars.add(new int[]{position[i], speed[i]});
        }
        cars.sort((a,b)->Integer.compare(b[0],a[0]));
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(cars.get(0));
        for(int i=1; i<n;i++){
            int[] last = stack.peek();
            int[] curr = cars.get(i);
            double timeLast = (double)(target-last[0])/last[1];
            double currTime = (double)(target-curr[0])/curr[1];
            if(currTime>timeLast){
                stack.push(curr);
            }
        }
        return stack.size();
    }
}
