
public class ShortestPathGreedy
{
  static final int INF=999999; //GREEDY SSSP ALGORITHM
 public static void shortestPaths(int v,int[][] cost,int[] dist,int n)
   {
      boolean[] S=new boolean[n];
     for(int i=0;i<n;i++) //INITIALIZATION
       {
         S[i]=false;
          dist[i]=cost[v][i];
        }
        S[v]=true; //source included
        dist[v]=0;
        for(int num=1;num<=n-1;num++) //repeat n-1
           {
              int u=-1; //CHOOSE u SUCH THAT DIST[U] IS MINIMUM AND u NOT IN S
              int min=INF; 
              for(int i=0;i<n;i++)
               {
                  if(!S[i] && dist[i]<min)
                   {
                      min=dist[i];
                     u=i;
                    }

                }
                S[u]=true; //include u in S
                for(int w=0;w<n;w++) // update distances of vertices adjacent to u 
                {
                    if(!S[w] && cost[u][w]!=INF)
                    {
                        if(dist[w]>dist[u]+cost[u][w])
                        {
                            dist[w]=dist[u]+cost[u][w];
                        }
                    }
                }
            }

    }
    public static void main(String[] args)
    {
        int n=5;
        int[][] cost=
        {
            {0,10,INF,30,100},
            {INF,0,50,INF,INF},
            {INF,INF,0,INF,10},
            {INF,INF,20,0,60},
            {INF,INF,INF,INF,0}
        };
       int source=0;
       int[] dist=new int[n];
       shortestPaths(source,cost,dist,n);   
       System.out.println("Shortest distances from sources"+source+":");
       for(int i=0;i<n;i++)
        {
         System.out.println("To vertex"+i+"="+dist[i]);
        }   
    }
}
