package algorithms;

import model.Edge;
import model.Graph;

import java.util.*;

public class Prim {

    public static class Result {
        public List<Edge> mstEdges;
        public int totalCost;
        public double timeMs;

        // Метрики операций
        public long heapExtractions;
        public long heapInserts;
        public long edgeChecks;
        public long comparisons;

        public long getOperationsCount() {
            return heapExtractions + heapInserts + edgeChecks + comparisons;
        }
    }


    private static class PQNode implements Comparable<PQNode> {
        String from;
        String to;
        int weight;

        PQNode(String from, String to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(PQNode o) {
            return Integer.compare(this.weight, o.weight);
        }
    }

    public static Result run(Graph graph) {
        long t0 = System.nanoTime();
        Result res = new Result();
        res.mstEdges = new ArrayList<>();
        res.totalCost = 0;
        res.heapExtractions = 0;
        res.heapInserts = 0;
        res.edgeChecks = 0;
        res.comparisons = 0;


        Map<String, List<Edge>> adj = new HashMap<>();
        for (String v : graph.nodes) adj.put(v, new ArrayList<>());
        for (Edge e : graph.edges) {

            adj.get(e.from).add(new Edge(e.from, e.to, e.weight));
            adj.get(e.to).add(new Edge(e.to, e.from, e.weight));
        }

        if (graph.nodes.isEmpty()) {
            res.timeMs = (System.nanoTime() - t0) / 1_000_000.0;
            return res;
        }

        Set<String> inMST = new HashSet<>();
        PriorityQueue<PQNode> pq = new PriorityQueue<>();

        String start = graph.nodes.get(0);
        inMST.add(start);

        for (Edge e : adj.get(start)) {
            pq.add(new PQNode(e.from, e.to, e.weight));
            res.heapInserts++;
        }

        while (!pq.isEmpty() && res.mstEdges.size() < graph.nodes.size() - 1) {
            PQNode cur = pq.poll();
            res.heapExtractions++;

            if (inMST.contains(cur.to)) continue;


            res.mstEdges.add(new Edge(cur.from, cur.to, cur.weight));
            res.totalCost += cur.weight;
            inMST.add(cur.to);


            for (Edge nei : adj.get(cur.to)) {
                res.edgeChecks++;
                if (inMST.contains(nei.to)) continue;

                res.comparisons++;
                pq.add(new PQNode(nei.from, nei.to, nei.weight));
                res.heapInserts++;
            }
        }

        res.timeMs = (System.nanoTime() - t0) / 1_000_000.0;
        return res;
    }
}
