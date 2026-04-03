class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int minprice=Integer.MAX_VALUE;
        for (int i=0;i<prices.length;i++){
            if(minprice > prices[i]){
                minprice=prices[i];
            }else{
                int p=prices[i]-minprice;
                if(p>profit){
                    profit=p;
                }
            }
        }
       return profit;
    }
}