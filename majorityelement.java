public class majorityelement {
     public static void main(String[] args)
     {
        int arr[]={3,2,3,2,2};
        int candidate=arr[0];
        int count=0;
        for(int i:arr)
        {
            if(count==0)
            {
                candidate=i;
            }
            if(candidate==i)
            {
                count++;
            }
            else
            {
                count--;
            }
        }
        System.out.println(candidate);
     }
}
