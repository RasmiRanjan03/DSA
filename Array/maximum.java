class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int num :nums){
            sum+=num;
            max=max>sum?max:sum;
            sum=sum<0?0:sum;
            
        }
        return max;
    }
}