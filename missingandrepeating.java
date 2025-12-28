public class missingandrepeating {
    public static void main(String[] args)
    {
        int arr[]={5,1,4,2,3,6,7,8,9,10,10};
        int n=arr.length;
        int a[] = new int[n+1];
        for(int i=0;i<n;i++)
        {
            a[arr[i]]++;     
        }
         for(int i=1;i<n;i++)
        {
            if(a[i]==0)
            {
                System.out.println("Missing Element: "+i);
            }
            else if(a[i]>1)
            {
                System.out.println("Repeating Element: "+i);
            }
        }
    }   
}
