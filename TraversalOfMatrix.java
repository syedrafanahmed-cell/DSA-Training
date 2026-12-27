import java.util.*;

class TraversalOfMatrix
{
    public static void main(String args[])
    {
        int[][] mat = {{10,20,30},{40,50,60},{70,80,90}};

        ArrayList<Integer> result = new ArrayList<>();

        int top=0;
        int bottom = mat.length-1;
        int left = 0;
        int right = mat[0].length-1;

        while(top<=bottom && left<=right)
        {
            for(int i=left;i<=right;i++)
            {
                result.add(mat[top][i]);
            }
            top++;


            for(int i=top;i<=bottom;i++)
            {
                result.add(mat[i][right]);
            }
            right--;


            for(int i=right;i>=left;i--)
            {
                result.add(mat[bottom][i]);
            }
            bottom--;


            for(int i=bottom;i>=top;i--)
            {
                result.add(mat[left][i]);
            }
            left++;


        }

        System.out.println(result);

        Iterator itr = result.iterator();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+ " ");
        }
    }
}