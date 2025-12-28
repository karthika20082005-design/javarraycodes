import java.util.*;
public class mergeintervals {
    public static void main(String[] args)
    {
        int arr[][]={{1,4},{4,5}};
        Arrays.sort(arr, (a,b)->a[0]-b[0]);
        List<int[]> merged=new ArrayList<>();
        for(int[] i:arr)
        {
            if(merged.isEmpty()||merged.get(merged.size()-1)[1]<i[0])
            {
                merged.add(i);
            }
            else
            {
                 merged.get(merged.size()-1)[1]=Math.max(merged.get(merged.size()-1)[1],i[1]);
            }
        }
        for(int[] i:merged)
        {
            System.out.println(Arrays.toString(i));
        }
    }
}
