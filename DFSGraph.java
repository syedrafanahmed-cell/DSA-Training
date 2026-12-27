import java.util.*;

class DFSGraph
{
    public static void main(String args[])
    {
        HashMap<String,List<String>> graph = new HashMap<>();

        Stack<String> stack = new Stack<>();
        HashSet<String> visited = new HashSet<>();

        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("E", "D"));
        graph.put("C", Arrays.asList("F"));
        graph.put("D", new ArrayList<>());
        graph.put("E", Arrays.asList("F"));
        graph.put("F", new ArrayList<>());

        String start = "A";
        stack.push(start);

        while(!stack.isEmpty())
        {
            String node = stack.pop();
            
            while (!visited.contains(node)) 
            {
                visited.add(node);
                System.out.println(node);
                for(String neigh : graph.get(node))
                {
                    if(!visited.contains(neigh))
                    {
                        stack.push(neigh);
                    }
                }

            }
        }
    }
}