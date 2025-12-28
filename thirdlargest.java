public class thirdlargest {
    public static void main(String[] args)
    {
        int i,largest=Integer.MIN_VALUE,sl=Integer.MIN_VALUE,tl=Integer.MIN_VALUE;
        int arr[]={5,1,4,2,3};
        int n=arr.length;
        for(i=0;i<n;i++)
        {
            if(arr[i]>largest)
            {
                tl=sl;
                sl=largest;
                largest = arr[i];
            }
            else if( arr[i]>sl && arr[i]!=largest){
                tl=sl;
                sl=arr[i];
            }
            else if (arr[i]!=largest && arr[i]!=sl && arr[i]>tl)
                tl=arr[i];
        }
        System.out.println(tl);
    }
}
