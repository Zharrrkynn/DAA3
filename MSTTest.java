import algorithms.Kruskal;
import algorithms.Prim;
import model.Edge;
import model.Graph;
import org.junit.jupiter.api.Test;
import utils.UnionFind;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MSTTest {


    private boolean isAcyclic(List<Edge> edges, List<String> nodes) {
        UnionFind uf = new UnionFind();
        for (String v : nodes) uf.makeSet(v);
        for (Edge e : edges) {
            String r1 = uf.find(e.from);
            String r2 = uf.find(e.to);
            if (r1.equals(r2)) return false;
            uf.union(r1, r2);
        }
        return true;
    }


    private boolean isConnected(List<Edge> edges, List<String> nodes) {
        UnionFind uf = new UnionFind();
        for (String v : nodes) uf.makeSet(v);
        for (Edge e : edges) uf.union(e.from, e.to);
        String root = uf.find(nodes.get(0));
        for (String v : nodes)
            if (!uf.find(v).equals(root)) return false;
        return true;
    }

    @Test
    void testSmallGraphCorrectness() {

        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 1),
                new Edge("A", "C", 4),
                new Edge("B", "C", 2),
                new Edge("B", "D", 5),
                new Edge("C", "D", 3)
        );
        Graph graph = new Graph(1, nodes, edges);

        Kruskal.Result kr = Kruskal.run(graph);
        Prim.Result pr = Prim.run(graph);


        assertEquals(kr.totalCost, pr.totalCost, "Prim и Kruskal должны дать одинаковый cost");
        assertEquals(6, kr.totalCost, "Ожидаемая стоимость MST = 6");


        assertEquals(nodes.size() - 1, kr.mstEdges.size(), "MST должен содержать V-1 рёбер");


        assertTrue(isAcyclic(kr.mstEdges, nodes), "MST не должен содержать циклов");


        assertTrue(isConnected(kr.mstEdges, nodes), "MST должен быть связным");


        assertTrue(kr.timeMs >= 0);
        assertTrue(kr.getOperationsCount() >= 0);
        assertTrue(pr.timeMs >= 0);
        assertTrue(pr.getOperationsCount() >= 0);
    }

    @Test
    void testDisconnectedGraph() {

        List<String> nodes = Arrays.asList("A", "B", "C");
        List<Edge> edges = Collections.singletonList(
                new Edge("A", "B", 2)
        );
        Graph graph = new Graph(2, nodes, edges);

        Kruskal.Result kr = Kruskal.run(graph);
        Prim.Result pr = Prim.run(graph);


        assertTrue(kr.mstEdges.size() < nodes.size() - 1);
        assertTrue(pr.mstEdges.size() < nodes.size() - 1);
    }

    @Test
    void testConsistencyBetweenRuns() {

        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 1),
                new Edge("A", "C", 4),
                new Edge("B", "C", 2),
                new Edge("B", "D", 5),
                new Edge("C", "D", 3)
        );
        Graph graph = new Graph(3, nodes, edges);

        Kruskal.Result kr1 = Kruskal.run(graph);
        Kruskal.Result kr2 = Kruskal.run(graph);
        Prim.Result pr1 = Prim.run(graph);
        Prim.Result pr2 = Prim.run(graph);

        assertEquals(kr1.totalCost, kr2.totalCost);
        assertEquals(pr1.totalCost, pr2.totalCost);
    }
}
