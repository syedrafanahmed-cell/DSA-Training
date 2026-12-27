class AditionOfMatrix
{
    public static void main(String args[])
    {
        int[][] mat1 = {{10,20},{30,40}};
        int[][] mat2 = {{50,60},{70,80}};

        int rows = mat1.length;
        int cols = mat1[0].length;

        int res[][] = new int[rows][cols];

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                res[i][j]=mat1[i][j]+mat2[i][j];

            }
        }

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                System.out.print(res[i][j]+ " ");
            }

            System.out.println();
        }
    }
}