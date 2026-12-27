class TransposeOfMatrix
{
    public static void main(String args[])
    {
        int[][] mat = {{10,20,30},{40,50,60},{70,80,90}};

        int rows = mat.length;
        int cols = mat[0].length;

        int transpose[][] = new int[rows][cols];

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                transpose[i][j]= mat[j][i];
            }
        }

         for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }

    }
}