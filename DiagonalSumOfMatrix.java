class DiagonalSumOfMatrix
{
    public static void main(String args[])
    {
        int[][] mat = {{10,20,30},{40,50,60},{70,80,90}};

        int rows = mat.length;
        int cols = mat[0].length;

        int suml = 0;
        int sumr = 0;
        int ldia = 0;
        int rdia = 0;


        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                if(i==j)
                {
                    suml += mat[i][j];
                    ldia = suml;
                }
            }
        }
        System.out.println("Sum of left diagonal is : "+ldia);

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                if(i+j==mat[0].length-1)
                {
                    sumr += mat[i][j];
                    rdia = sumr;

                }
            }
        }
        System.out.println("Sum of right diagonal is :"+rdia);

        int res = ldia+rdia;
        System.out.println("Sum of left and diagonal is :"+res);
    }
}