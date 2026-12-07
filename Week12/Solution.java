package btvn_week12;

import java.io.*;
import java.util.*;

public class Solution {

    static class Edge {
        int to;
        int w;
        Edge(int to, int w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node implements Comparable<Node> {
        int v;
        long d;
        Node(int v, long d) {
            this.v = v;
            this.d = d;
        }
        @Override
        public int compareTo(Node o) {
            return Long.compare(this.d, o.d);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            List<List<Edge>> adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            int s = Integer.parseInt(br.readLine().trim());

            long[] dist = new long[n + 1];
            Arrays.fill(dist, Long.MAX_VALUE);
            boolean[] visited = new boolean[n + 1];

            PriorityQueue<Node> pq = new PriorityQueue<>();
            dist[s] = 0;
            pq.add(new Node(s, 0));

            while (!pq.isEmpty()) {
                Node cur = pq.poll();
                int u = cur.v;

                if (visited[u]) continue;
                visited[u] = true;

                for (Edge e : adj.get(u)) {
                    if (!visited[e.to] && dist[u] + e.w < dist[e.to]) {
                        dist[e.to] = dist[u] + e.w;
                        pq.add(new Node(e.to, dist[e.to]));
                    }
                }
            }

            for (int i = 1; i <= n; i++) {
                if (i == s) continue;
                sb.append(dist[i] == Long.MAX_VALUE ? -1 : dist[i]).append(' ');
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
