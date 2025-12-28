public class kthelement {
    public static void main(String[] args)
    {
        int a[]={2, 3, 6, 7, 9};
        int b[]={1, 4, 5, 8, 10};
        int i=0,j=0;
        int m=a.length,n=b.length;
        int count=0,k=5;
        while(i<m && j<n)
        {
            if(a[i]<=b[j])
            {
                count ++;
                if(count == k)
                {
                    System.out.println(a[i]);
                }
                i++;
            }
            else
            {
               count ++;
                if(count == k)
                {
                    System.out.println(b[j]);
                }
                j++; 
            }
        }
        while(i<m)
        {
            count ++;
                if(count == k)
                {
                    System.out.println(a[i]);
                }
                i++;
        }
        while(j<n)
        {
            count ++;
                if(count == k)
                {
                    System.out.println(b[j]);
                }
                j++;
        }
    }    
}
