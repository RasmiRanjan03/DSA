class Solution {
    public int[] productExceptSelf(int[] nums) {
       int [] sol=new int[nums.length];
       int m=1;
       sol[0]=1;
       for (int i=1;i<nums.length;i++){
        m*=nums[i-1];
        sol[i]=m;
       } 
       m=1;
       for (int i=nums.length-1;i>0;i--){
            m*=nums[i];
            sol[i-1]*=m;
       }
       return sol;
    }
}