//dfs matrix //
import java.util.Scanner;

public class DFSMatrix {

    private int V; // Number of vertices
    private int[][] adjMatrix; // Adjacency matrix

    // Constructor
    public DFSMatrix(int v) {
        V = v;
        adjMatrix = new int[v][v]; // Initialize adjacency matrix with 0
    }

    // Add an edge
    public void addEdge(int U, int V) {
        adjMatrix[U][V] = 1;
        // For undirected graph, also add:
        // adjMatrix[V][U] = 1;
    }
    private void DFSUtil(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");

        for (int i = 0; i < V; i++) {
            if (adjMatrix[v][i] == 1 && !visited[i]) {
                DFSUtil(i, visited);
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

        DFSMatrix g = new DFSMatrix(vertices);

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

