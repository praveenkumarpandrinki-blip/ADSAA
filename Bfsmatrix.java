
import java.util.*;

public class Bfsmatrix {
    private int v;
    private int[][] adj; // adjacency matrix

    public Bfsmatrix(int v) {
        this.v = v;
        adj = new int[v][v];
    }

    // Method to add values to adjacency matrix
    public void addEdge(int i, int j, int value) {
        adj[i][j] = value;
    }

    // BFS traversal
    public void BFS(int start) {
        boolean[] visited = new boolean[v];
        Arrays.fill(visited, false);

        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int vis = queue.poll();
            System.out.print(vis + " ");

            // Explore all adjacent vertices
            for (int i = 0; i < v; i++) {
                if (adj[vis][i] == 1 && !visited[i]) {
                    queue.add(i);
                    visited[i] = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of vertices:");
        int v = sc.nextInt();

        Bfsmatrix graph = new Bfsmatrix(v);

        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                int value = sc.nextInt();
                graph.addEdge(i, j, value);
            }
        }

        System.out.println("Enter starting vertex:");
        int start = sc.nextInt();

        System.out.println("BFS Traversal:");
        graph.BFS(start);

        sc.close();
    }
}

