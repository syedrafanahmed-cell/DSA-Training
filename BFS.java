import java.util.*;

class BFS
{
    public static void main(String args[])
    {
        HashMap<String,List<String>> graph = new HashMap<>();

        Queue<String> queue = new LinkedList<>(); 
        HashSet<String> visited = new HashSet<>();

        graph.put("A",Arrays.asList("B","C"));
        graph.put("B",Arrays.asList("D","E"));
        graph.put("C",Arrays.asList("F"));
        graph.put("D", new ArrayList());
        graph.put("E", Arrays.asList("F"));

        String start = "A";

        queue.add(start);
        visited.add(start);

        while(!queue.isEmpty())
        {
            String node = queue.poll();
            System.out.println(node);

            for(String neigh:graph.get(node))
            {
                if(!visited.contains(neigh))
                {
                    queue.add(neigh);
                    visited.add(neigh);
                }
            }
        }
    }
}