
import java.util.*;

public class DFSGraph {

    private int V; // Number of vertices
    private LinkedList<Integer>[] adj; // Adjacency list

    // Constructor
    public DFSGraph(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add an edge
    public void addEdge(int U, int V) {
        adj[U].add(V);
    }

    // DFS utility function (recursive)
    private void DFSUtil(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");

        // Visit all adjacent vertices
        for (int n : adj[v]) {
            if (!visited[n]) {
                DFSUtil(n, visited);
            }
        }
    }

    // DFS traversal
    public void DFS(int start) {
        boolean[] visited = new boolean[V];
        DFSUtil(start, visited);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int vertices = sc.nextInt();

        DFSGraph g = new DFSGraph(vertices);

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        System.out.println("Enter edges (U V):");
        for (int i = 0; i < edges; i++) {
            int U = sc.nextInt();
            int V = sc.nextInt();
            g.addEdge(U, V);
        }

        System.out.print("Enter starting vertex: ");
        int start = sc.nextInt();

        System.out.println("DFS Traversal starting from vertex " + start + ":");
        g.DFS(start);

        sc.close();
    }
}

