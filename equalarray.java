import java.util.Arrays;
public class equalarray {
    public static void main(String[] args)
    {
        int f=1;
        int a[]={1, 2, 5, 4, 0};
        int b[]={2, 4, 5, 0, 1};
        if(a.length!=b.length)
        {
            System.out.println("Arrays are not equal");
        }
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i=0;i<a.length;i++)
        {
            if(a[i]!=b[i])
            {
                f=0;
            }
        }
            if(f==1)
            {
                System.out.println("Arrays are equal");
            }
            else
            {
                System.out.println("Arrays are not equal");
            }
    }
    
}
