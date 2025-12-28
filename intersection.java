import java.util.ArrayList;
import java.util.Arrays;

public class intersection {
    public static void main(String[] args)
      {
        int a[]={1, 2, 3, 2, 1,4};
        int b[]={1,3, 2, 2, 3, 3, 2,5};
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> res=new ArrayList<>();
        int i=0,j=0;
        int m=a.length,n=b.length;
        while(i<m && j<n)
        {
            int x=a[i];
            int y=b[j];
            if(x<y)
            {
                i++;
            }
            else if(x>y)
            {
                j++;
            }
            else
            {
                if(res.isEmpty()||res.get(res.size()-1)!=x)
                 {
                     res.add(x);
                 }
                i++;
                j++;
            }
        }
        for(int k:res)
        {
            System.out.println(k);
        }
      }    
}
