package algorithms;

import model.Edge;
import model.Graph;
import utils.UnionFind;

import java.util.*;

public class Kruskal {

    public static class Result {
        public List<Edge> mstEdges;
        public int totalCost;
        public double timeMs;

        // Метрики операций
        public long sortComparisonsEstimate;
        public long edgeChecks;
        public long findOperations;
        public long unionOperations;

        public long getOperationsCount() {
            return sortComparisonsEstimate + edgeChecks + findOperations + unionOperations;
        }
    }

    public static Result run(Graph graph) {
        long t0 = System.nanoTime();
        Result res = new Result();
        res.mstEdges = new ArrayList<>();
        res.totalCost = 0;
        res.sortComparisonsEstimate = 0;
        res.edgeChecks = 0;
        res.findOperations = 0;
        res.unionOperations = 0;

        // Make set
        UnionFind uf = new UnionFind();
        for (String node : graph.nodes) uf.makeSet(node);

        // Sort edges
        List<Edge> edges = new ArrayList<>(graph.edges);
        Collections.sort(edges);
        // оценка сравнений сортировки: n * log2(n)
        if (!edges.isEmpty()) {
            res.sortComparisonsEstimate = (long) (edges.size() * (Math.log(edges.size()) / Math.log(2)));
        }

        for (Edge e : edges) {
            res.edgeChecks++;
            // два find
            res.findOperations++;
            String r1 = uf.find(e.from);
            res.findOperations++;
            String r2 = uf.find(e.to);

            if (r1 == null || r2 == null) continue;

            if (!r1.equals(r2)) {
                boolean merged = uf.union(r1, r2);
                if (merged) res.unionOperations++;
                res.mstEdges.add(e);
                res.totalCost += e.weight;
            }

            if (res.mstEdges.size() == graph.nodes.size() - 1) break;
        }


        res.timeMs = (System.nanoTime() - t0) / 1_000_000.0;
        return res;
    }
}
