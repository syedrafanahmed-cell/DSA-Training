import java.util.*;

class GraphAdjacencyMatrixDirected
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of nodes ");
        int nodes = sc.nextInt();
        System.out.println("Enter number of edges ");
        int edges = sc.nextInt();

        int[][] result = new int[nodes][nodes];

        for(int i=0;i<edges;i++)
        {
            int u = sc.nextInt();
            int v = sc.nextInt();
            result[u-1][v-1] = 1;

        }

        for(int i=0;i<nodes;i++)
        {
            for(int j=0;j<nodes;j++)
            {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    
    }
}

///////////////////////DIAGRAM IN NOTES///////////////////
//nodes = 4 , edges = 5    12 , 14 , 24 , 31 , 43

//OUTPUT:
//0 1 0 1
//0 0 0 1
//1 0 0 0 
//0 0 1 0 
