
public class Mergesort 
{
    //global array
    static int[]a={38,27,43,3,9,82,10};
    static int[]b=new int[a.length];
    static void mergeSort(int low,int high) //mergesort(low,high)
    {
      if(low<high)
      {
        int mid=(low+high)/2;
        mergeSort(low,mid);
        mergeSort(mid+1,high);
        mergeSort(low,mid,high);
      }
    }
    static void mergeSort(int low,int mid,int high)
    {
        int i=low;
        int j=mid+1;
        int k=low;
        while(i<= mid && j<=high)
        {
            if(a[i]<=a[j])
            {
                b[k]=a[i];
                i++;
            }else{
                b[k]=a[j];
            }
            k++;
        }
        if(i>mid)
        {
            for(int x=j;x<=high;x++)
            {
                b[k]=a[x];
                k++;
            }
        }else
        {
            for(int x=i;x<=mid;x++)
            {
                b[k]=a[x]; 
                k++;
            }
        }
         for(int x=low;x<=high;x++) // copying elemnts to original array
         {
            a[x]=b[x];
           }  }
      public static void main(String[] args)
      {
        mergeSort(0,a.length-1);
        System.out.println("sorted array:");
        for(int num :a)
        {
            System.out.println(num+"");
        }
      }
      
}
