public class maxsubarraysum {
    public static void main(String[] args)
    {
        int arr[]={2, 3, -8, 7, -1, 2, 3};
        int currentsum=arr[0];
        int maxsum=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            currentsum=Math.max(arr[i],currentsum+arr[i]);
            maxsum=Math.max(maxsum,currentsum);
        }
        System.out.println(maxsum);
    }
}
