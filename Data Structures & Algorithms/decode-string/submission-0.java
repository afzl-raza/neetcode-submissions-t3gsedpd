class Solution {
    public String decodeString(String s) {
        StringBuilder currStr = new StringBuilder();
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();
        int currNum = 0;
        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                currNum = currNum*10+(c-'0');
            }
            else if(c=='['){
                countStack.push(currNum);
                currNum = 0;
                stringStack.push(currStr);
                currStr = new StringBuilder();
            }
            else if (c==']'){
                int repeatedTimes =  countStack.pop();
                StringBuilder  prevStr = stringStack.pop();
                prevStr.append(currStr.toString().repeat(repeatedTimes));
                currStr = prevStr;

            }
            else{
                currStr.append(c);
            }

        }
        return currStr.toString();
        
    }
}