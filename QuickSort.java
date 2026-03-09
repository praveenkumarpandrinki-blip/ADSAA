
public class QuickSort
{
    static void interchange(int[]a,int i,int j) // swap elements
    {
      int temp=a[i];
      a[i]=a[j];
      a[j]=temp;

    }
   static int partition(int[]a ,int low,int high)
   {
    int pivot=a[low];
    int i=low+1;
    int j=high;
    while(i<j)
    {
        while(a[i]<=pivot && i<j)
            i++;
        while(a[j]>=pivot && j>i)
            j--;
        if(i<j)
            interchange(a,i,j);
    }
    interchange(a,low,j); // swap pivopt with a[j]
     return j;
   }
   static void quicksort(int[] a,int low,int high)
   {
    if(low<high)
    {
        int j=partition(a,low,high);
        quicksort(a,low,j-1);
        quicksort(a,j+1,high);
    }
   }
   public static void main(String[] args) {
       {
        int []a={65,70,75,80,85,60,55,50,45};
        quicksort(a,0,a.length-1);
        System.out.println("sorted array");
        for(int x:a)
            System.out.println(x+"");
       }
   }

}

 
