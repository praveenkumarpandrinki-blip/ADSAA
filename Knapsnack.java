
 public class Knapsnack 
{
 public static void main(String[]args) 
   {
      int n=3; //number of items
      int[] profit={60,100,120}; //profit p[i]
      int[] weight={10,20,30}; //weight w[i]
      int capacity=50; //knapsnack size m
      double maxprofit=knapsnackGreedy(n,profit,weight,capacity); //Run greedy knapsnack algorithm
   }
    static double knapsnackGreedy(int n,int[]p,int[]w,int m)
    {
        double[] ratio=new double[n];
        for(int i=0;i<n;i++)
            ratio[i]=(double)p[i]/w[i]; //profit weight ratio
        Integer[] index=new Integer[n]; //sort items by ratio
        for(int i=0;i<n;i++)
           index[i]=i;   
    
        double totalprofit=0.0;    //greedy selection
        int remainingCapacity=m;
        for(int i:index)
        {
            if(w[i]<=remainingCapacity)
            {
                remainingCapacity-=w[i];
                totalprofit +=p[i];
            }else{
                totalprofit +=ratio[i]*remainingCapacity; //include fractionpart
                break;
            }
        }
        return totalprofit;
    }
}
    

