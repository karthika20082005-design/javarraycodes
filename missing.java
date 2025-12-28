public class missing {
     public static void main(String[] args)
    {
        int i,m=0;
        int arr[]={1,2,3,4,5,6,7,8,10};
        int n=arr.length;
        for(i=0;i<n-1;i++)
        {
            if(arr[i+1]!= arr[i]+1)
            {
                m=arr[i]+1;
               System.out.println("The Missing Element is:" + m);
            }
        }
    }
}
