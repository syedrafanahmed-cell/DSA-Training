class BubbleSort
{
    public static void main(String args[])
    {
        int[] arr = {10,50,40,30,20};
        int n = arr.length-1;
        int temp;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        for(int ele:arr)
        {
            System.out.print(ele+" ");
        }
    }
}