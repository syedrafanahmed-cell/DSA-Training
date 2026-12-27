class MatrixPrint
{
    public static void main(String args[])
    {
        int[][] mat = {{10,20},{30,40}};

        int rows = mat.length;
        int cols = mat[0].length;

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                System.out.print(mat[i][j]+ " ");
            }
            System.out.println();
        }

    }
}