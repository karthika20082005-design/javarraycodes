import java.util.Arrays;
public class subset {
    public static void main(String[] args)
    {
        int i=0,j=0;
        int a[]={1,2,3,4,5};
        int b[]={3,4,5};
        Arrays.sort(a);
        Arrays.sort(b);
       while(i<a.length && j<b.length)
        {
        if(a[i]==b[j])
        {
            i++;
            j++;
        }
        else if(a[i]<b[j])
        {
            i++;
        }
        else
        {
            System.out.println("b is not a subset of a");
        }
        }
        System.out.println("b is a subset of a");
    }    
}
