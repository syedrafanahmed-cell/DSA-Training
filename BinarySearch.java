import java.util.*;

class BinarySearch
{
    public static int BS(int[] arr,int target)
    {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        int low = 0;
        int high = arr.length-1;
        while(low<=high)
        {
            int mid = low+(high-low)/2;
            if(arr[mid]==target)
            {
                return mid;
            }
            else if(target<arr[mid])
            {
                high = mid-1;
            }
            else if(target>arr[mid])
            {
                low = mid+1;
            }
        }
        return -1;
    } 

    public static void main(String args[])
    {
        int[] arr = {90,50,10,40,30};
        int target = 10;

        int res = BS(arr,target);
        if(res!=-1)
        {
            System.out.println("Element found at "+res);
        }
        else
        {
            System.out.println("Not found");
        }
    }
}