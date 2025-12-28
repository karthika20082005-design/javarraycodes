import java.util.*;
public class longestsubarraylength {
      public static void main(String[] args)
      {
        int arr[]={-5, 8, -14, 2, 4, 12};
        int k=-5;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0,maxlen=0;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
            if(sum==k)
            {
                maxlen=i+1;
            }
            if(map.containsKey(sum-k))
            {
                int len = i-map.get(sum-k);
                maxlen = Math.max(maxlen,len);
            }
            if(!map.containsKey(sum))
            {
                map.put(sum,i);
            }
        }
        System.out.println(maxlen);
      }
}
