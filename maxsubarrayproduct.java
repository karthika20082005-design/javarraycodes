public class maxsubarrayproduct {
     public static void main(String[] args)
     {
        int arr[]={-2, 6, -3, -10, 0, 2};
        int maxprod=arr[0];
        int minprod=arr[0];
        int result=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            int temp=maxprod;
            maxprod=Math.max(arr[i],Math.max(maxprod*arr[i],minprod*arr[i]));
            minprod=Math.min(arr[i],Math.min(temp*arr[i],minprod*arr[i]));
            result=Math.max(result,maxprod);
        }
        System.out.println(result);
     }   
}
