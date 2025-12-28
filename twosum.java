import java.util.*;
public class twosum
{
    public static void main(String[] args)
    {
        int arr[] = {1,2,3,4,5};
        Arrays.sort(arr);
        int target=5;
        int left = 0;
        int right = arr.length-1;
        List<List<Integer>> res = new ArrayList<>();
        while(left<right)
        {
            int sum = arr[left]+arr[right];
            if(sum == target)
            {
                res.add(Arrays.asList(arr[left],arr[right]));
                while(left<right && arr[left] == arr[left+1])left ++;
                while(left<right && arr[right] == arr[right-1])right--;
                left++;
                right--;
            }
            else if(sum<target)
            {
                left ++;
            }
            else
            {
                right --;
            }
        }
        for(List<Integer> i:res)
        {
            System.out.println(i);
        }
    }
}
