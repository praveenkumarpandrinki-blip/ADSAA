
import java.util.*;

public class Bfsadjlist 
{
    private int n;
    private LinkedList<Integer>[] adjList;

    Bfsadjlist(int n)
    {
        this.n = n;
        adjList = new LinkedList[n];
        for(int i = 0; i < n; i++)
        {
            adjList[i] = new LinkedList<>();
        }
    }

    void addEdge(int u, int v)
    {
        adjList[u].add(v);
        adjList[v].add(u);
    }

    void bft(int startVertex)
    {
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.add(startVertex);

        System.out.println("Breadth First Traversal:");

        while(!queue.isEmpty())
        {
            int current = queue.poll();
            System.out.print(current + " ");

            for(int neighbor : adjList[current])
            {
                if(!visited[neighbor])
                {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args)
    {
        Bfsadjlist bfs = new Bfsadjlist(5); // ✔ increased size

        bfs.addEdge(0, 4);
        bfs.addEdge(0, 1);
        bfs.addEdge(1, 2);

        bfs.bft(0); // ✔ call BFS
    }
}
