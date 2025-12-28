public class maxminelement {
    public static void main(String[] args)
    {
        int i,largest=Integer.MIN_VALUE,smallest=Integer.MAX_VALUE;
        int arr[]={5,1,4,2,3};
        int n=arr.length;
        for(i=0;i<n;i++)
        {
            if(arr[i]>largest)
            {
                largest = arr[i];
            }
        }
        System.out.println(largest);
         for(i=0;i<n;i++)
        {
            if(arr[i]<smallest)
            {
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }   
}
