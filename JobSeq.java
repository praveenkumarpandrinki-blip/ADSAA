class job {
    char id;  // JOB NAME
    int d, p; // DEADLINE AND PROFIT
}

public class JobSeq {
    public static void main(String args[]) {

        char id[] = {'A','B','C','D','E'};
        int d[] = {2,1,2,1,3};
        int p[] = {100,19,27,25,15};
        int n = 5;

        job j[] = new job[n];

        
        for(int i = 0; i < n; i++)  // store jobs
       {
            j[i] = new job();
            j[i].id = id[i];
            j[i].d = d[i];
            j[i].p = p[i];
        }

        // Sort jobs by profit (Descending)
        for(int i = 0; i < n; i++)
       {
            for(int k = i+1; k < n; k++) 
            {
                if(j[i].p < j[k].p) 
                {
                    job t = j[i];
                    j[i] = j[k];
                    j[k] = t;
                }
            }
        }

        char slot[] = new char[3];   // Max deadline = 3
        boolean used[] = new boolean[3];
        int profit = 0;

    
        for(int i = 0; i < n; i++)  //job sequencing
        {
            for(int k = j[i].d - 1; k >= 0; k--)
           {
                if(!used[k]) 
                {
                    used[k] = true;
                    slot[k] = j[i].id;
                    profit += j[i].p;
                    break;
                }
            }
        }

        
        System.out.println("Selected Jobs:");  
        for(int i = 0; i < 3; i++)
       {
            if(used[i])
           {
                System.out.print(slot[i] + " ");
           }
        }
         System.out.print("\nprofit="+profit);
        
    }
}

