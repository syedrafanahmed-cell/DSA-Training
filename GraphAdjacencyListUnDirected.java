import java.util.*;

class GraphAdjacencyListUnDirected
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer,ArrayList<Integer>> graph = new HashMap<>();
        
        int nodes = sc.nextInt();
        int edges = sc.nextInt();

        for(int i=1;i<=nodes;i++)
        {
            graph.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges;i++)
        {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for(int i=1;i<=nodes;i++)
        {
            Collections.sort(graph.get(i));
        }

        for(int i=1;i<=nodes;i++)
        {
            System.out.print(i+" : ");
            for(int j:graph.get(i))
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
}