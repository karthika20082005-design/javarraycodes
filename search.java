public class search {
     public static void main(String[] args)
    {
        int i,target =5,s=0;
        int arr[]={5,1,4,2,3};
        int n=arr.length;
        for(i=0;i<n;i++)
        {
            if(arr[i]== target)
            {
                s=i+1;
                System.out.println("The Element is found on the array at the posistion is " + s);
            }
        }
    }   
}
