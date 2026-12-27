class SelectionSort
{
    public static void main(String args[])
    {
        int[] arr = {10,50,40,30,20};
        int n = arr.length;
        int min_ind;

        for(int i=0;i<n;i++)
        {
            min_ind = i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]<
                    arr[min_ind])
                {
                    min_ind = j;
                }
            }
             int temp = arr[i];
            arr[i] = arr[min_ind];
            arr[min_ind] = temp;
        }

        for(int ele:arr)
        {
            System.out.print(ele+" ");
        }
    }
}