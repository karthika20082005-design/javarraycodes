public class trappingrainwater {
    public static void main(String[] args)
    {
       int arr[]={3, 0, 1, 0, 4, 0, 2};
       int water=0;
       int leftmax[]=new int[arr.length];
       int rightmax[]=new int[arr.length];
       leftmax[0]=arr[0];
       rightmax[arr.length-1]=arr[arr.length-1];
       for(int i=1;i<arr.length;i++)
       {
        leftmax[i]=Math.max(leftmax[i-1],arr[i]);
       }
       for(int i=arr.length-2;i>=0;i--)
       {
        rightmax[i]=Math.max(rightmax[i+1],arr[i]);
       }
       for(int i=0;i<arr.length;i++)
       {
        water+=Math.min(leftmax[i],rightmax[i])-arr[i];
       }
       System.out.println(water);
    }
}
