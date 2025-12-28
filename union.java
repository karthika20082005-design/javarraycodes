import java.util.*;
public class union {
      public static void main(String[] args)
      {
        int a[]={1, 2, 3, 2, 1,4};
        int b[]={3, 2, 2, 3, 3, 2,5};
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
                remdup(res,x);
                i++;
            }
            else if(x>y)
            {
                remdup(res,y);
                j++;
            }
            else
            {
                remdup(res,y);
                i++;
                j++;
            }
        }
        while(i<m)
        {
            int x= a[i];
            remdup(res,x);
            i++;
        }
        while(j<n)
        {
            int y=b[j];
            remdup(res,y);
            j++;
        }
        for(int k:res)
        {
            System.out.println(k);
        }
      }
      public static void remdup(ArrayList<Integer> res,int val)
      {
        if(res.isEmpty()||res.get(res.size()-1)!=val)
        {
            res.add(val);
        }

      }  
}
