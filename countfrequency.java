import java.util.*;
public class countfrequency {
    public static void main(String[] args)
    {
       int arr[]={1,1,2,2,3,3,4,4,5,5,6,7};
       int[] result=new int[arr.length];
       HashMap<Integer,Integer>map =new HashMap<>();
       for(int i:arr)
       {
        map.put(i,map.getOrDefault(i,0)+1);
       }
       for(int i=1;i<result.length;i++)
       {
        result[i-1]=map.get(arr[i]);
       }
       for(int i=0;i<result.length-1;i++)
       {
        System.out.println(+result[i]);
       }
    }   
}
