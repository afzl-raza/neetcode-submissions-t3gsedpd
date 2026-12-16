class Solution {
    public boolean isValid(int[] weights, int days, int target){
        int currDays = 1;
        int currWeights= 0;
        for(int i=0;i<weights.length;i++){
            if(currWeights+weights[i]>target){
                currDays++;
                currWeights=weights[i];
            }
            else{
                currWeights+=weights[i];
            }
            if(currDays>days) return false;
        }
        return(currDays<=days)?true:false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int left = 1;
        int right = 0;
        for(int weight:weights){
            left= Math.max(left,weight);
            right+=weight;
        }
        while(left<=right){
            int mid = left+(right-left)/2;
            if(isValid(weights, days, mid)){
                // max = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        return left;
        
    }
}