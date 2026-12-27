import java.util.*;

class GraphAdjacenecyMatrixUndirected
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of nodes ");
        int nodes = sc.nextInt();
        System.out.println("Enter number of edges ");
        int edges = sc.nextInt();
        int[][] result = new int[nodes][nodes];

        for(int i=0;i<edges;i++)
        {
            int u = sc.nextInt();
            int v = sc.nextInt();
            result[u-1][v-1] = 1;
            result[v-1][u-1] = 1;
        }

        for(int i=0;i<nodes;i++)
        {
             for(int j=0;j<nodes;j++)
             {
                System.out.print(result[i][j]+ " ");
             }
             System.out.println();
        }
    }
}

////nodes = 4  edges = 5
/// 12 , 14 , 24 , 31 , 43
/// 
/// OUTPUT:
/// 0 1 1 1
/// 1 0 0 1
/// 1 0 0 1
/// 1 1 1 0