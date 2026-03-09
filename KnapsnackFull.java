class KnapsnackFull
{
  public static void main(String args[])
  {
    int[] weight={2,3,4};    // weights
    int[] profit ={1,2,5};  //profit
    int capacity=6;        //knapsnack capacity
    int n=weight.length;
    int[][] dp=new int[n+1][capacity+1];
    for(int i=1;i<=n;i++)
    {
      for(int w=0;w<=capacity;w++)
      {
        if(weight[i-1]<=w)
           {
             dp[i][w]=Math.max(dp[i-1][w],profit[i-1]+dp[i-1][w-weight[i-1]]);
           }
        else
          {
            dp[i][w]=dp[i-1][w];
          }
      }
    }
    System.out.println("Optimal profit="+dp[n][capacity]);

  } 
}
