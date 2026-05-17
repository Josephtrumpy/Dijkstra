import java.util.*;
import java.io.*;

public class DijkstraAssignment {

    static class Edge {
        int to;
        int weight;

        Edge(int t, int w) {
            to = t;
            weight = w;
        }
    }

    public static void main(String[] args) {
        String filename = "dijkstra.txt";

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));

            int n = Integer.parseInt(br.readLine().trim());
            List<List<Edge>> graph = new ArrayList<>();

            for (int lcv = 0; lcv < n; lcv++) {
                graph.add(new ArrayList<Edge>());
            }

            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                int u = Integer.parseInt(parts[0]);
                int v = Integer.parseInt(parts[1]);
                int w = Integer.parseInt(parts[2]);

                graph.get(u).add(new Edge(v, w));
                graph.get(v).add(new Edge(u, w));
            }

            br.close();

            dijkstra(graph, n);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void dijkstra(List<List<Edge>> graph, int n) {
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[] { 0, 0 });

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int distance = current[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;

            System.out.println("Processing node " + node + " (distance: " + distance + ")");
            printQueue(pq);

            for (Edge edge : graph.get(node)) {
                int next = edge.to;
                int newDist = distance + edge.weight;

                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    pq.add(new int[] { next, newDist });
                }
            }
        }

        System.out.println("Final Distances from Node 0:");

        for (int lcv = 0; lcv < n; lcv++) {
            System.out.println("Node " + lcv + ": " + dist[lcv]);
        }
    }

    public static void printQueue(PriorityQueue<int[]> pq) {
        List<int[]> list = new ArrayList<>(pq);
        list.sort(Comparator.comparingInt(a -> a[1]));

        System.out.print("Queue: [");

        for (int lcv = 0; lcv < list.size(); lcv++) {
            int[] item = list.get(lcv);
            System.out.print("(" + item[0] + ", " + item[1] + ")");

            if (lcv < list.size() - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
        System.out.println();
    }
}
