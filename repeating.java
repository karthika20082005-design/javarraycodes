public class repeating {
     public static void main(String[] args)
    {
        int i;
        int arr[]={1,2,3,4,5,6,7,8,9,10,10};
        int n=arr.length;
        for(i=0;i<n-1;i++)
        {
            if(arr[i+1]== arr[i])
            {
                System.out.println("The Repeating Element is:" +arr[i]);
            }
        }
    }   
}
