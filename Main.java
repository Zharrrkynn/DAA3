import algorithms.Kruskal;
import algorithms.Prim;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import model.Edge;
import model.Graph;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class Main {


    private static JsonObject buildOutputForGraph(Graph graph, Kruskal.Result kr, Prim.Result pr) {
        JsonObject obj = new JsonObject();
        obj.addProperty("graph_id", graph.id);

        JsonObject inputStats = new JsonObject();
        inputStats.addProperty("vertices", graph.nodes.size());
        inputStats.addProperty("edges", graph.edges.size());
        obj.add("input_stats", inputStats);


        JsonObject krObj = new JsonObject();
        JsonArray krEdges = new JsonArray();
        for (Edge e : kr.mstEdges) {
            JsonObject eObj = new JsonObject();
            eObj.addProperty("from", e.from);
            eObj.addProperty("to", e.to);
            eObj.addProperty("weight", e.weight);
            krEdges.add(eObj);
        }
        krObj.add("mst_edges", krEdges);
        krObj.addProperty("total_cost", kr.totalCost);
        krObj.addProperty("mst_exists", kr.mstEdges.size() == graph.nodes.size() - 1);
        krObj.addProperty("sort_comparisons_estimate", kr.sortComparisonsEstimate);
        krObj.addProperty("edge_checks", kr.edgeChecks);
        krObj.addProperty("find_operations", kr.findOperations);
        krObj.addProperty("union_operations", kr.unionOperations);
        krObj.addProperty("operations_count", kr.getOperationsCount());
        krObj.addProperty("time_ms", kr.timeMs);
        obj.add("kruskal", krObj);


        JsonObject prObj = new JsonObject();
        JsonArray prEdges = new JsonArray();
        for (Edge e : pr.mstEdges) {
            JsonObject eObj = new JsonObject();
            eObj.addProperty("from", e.from);
            eObj.addProperty("to", e.to);
            eObj.addProperty("weight", e.weight);
            prEdges.add(eObj);
        }
        prObj.add("mst_edges", prEdges);
        prObj.addProperty("total_cost", pr.totalCost);
        prObj.addProperty("mst_exists", pr.mstEdges.size() == graph.nodes.size() - 1);
        prObj.addProperty("heap_extractions", pr.heapExtractions);
        prObj.addProperty("heap_inserts", pr.heapInserts);
        prObj.addProperty("edge_checks", pr.edgeChecks);
        prObj.addProperty("comparisons", pr.comparisons);
        prObj.addProperty("operations_count", pr.getOperationsCount());
        prObj.addProperty("time_ms", pr.timeMs);
        obj.add("prim", prObj);

        return obj;
    }

    public static void main(String[] args) {
        String dataDir = "data";
        String inputFile = dataDir + "/dataset_small.json";    // по умолчанию
        String outputFile = "output/output.json";

        if (args.length >= 1) inputFile = args[0];
        if (args.length >= 2) outputFile = args[1];

        try {

            Reader reader = new FileReader(inputFile);
            JsonObject input = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray graphsArray = input.getAsJsonArray("graphs");


            List<Graph> graphs = new ArrayList<>();
            Gson gson = new Gson();
            for (JsonElement el : graphsArray) {
                JsonObject g = el.getAsJsonObject();
                int id = g.get("id").getAsInt();
                Type listType = new TypeToken<List<String>>(){}.getType();
                List<String> nodes = gson.fromJson(g.getAsJsonArray("nodes"), listType);

                List<Edge> edges = new ArrayList<>();
                for (JsonElement ee : g.getAsJsonArray("edges")) {
                    JsonObject eo = ee.getAsJsonObject();
                    edges.add(new Edge(
                            eo.get("from").getAsString(),
                            eo.get("to").getAsString(),
                            eo.get("weight").getAsInt()
                    ));
                }

                graphs.add(new Graph(id, nodes, edges));
            }

            
            JsonArray results = new JsonArray();
            for (Graph graph : graphs) {
                System.out.println("Processing graph id=" + graph.id + " (V=" + graph.nodes.size() + ", E=" + graph.edges.size() + ")");
                Kruskal.Result kr = Kruskal.run(graph);
                Prim.Result pr = Prim.run(graph);
                JsonObject out = buildOutputForGraph(graph, kr, pr);
                results.add(out);
            }

            JsonObject finalOut = new JsonObject();
            finalOut.add("results", results);

            // ensure output dir exists
            File outFile = new File(outputFile);
            outFile.getParentFile().mkdirs();

            try (Writer w = new FileWriter(outFile)) {
                Gson gsonPretty = new GsonBuilder().setPrettyPrinting().create();
                gsonPretty.toJson(finalOut, w);
            }

            System.out.println("Done. Results written to " + outputFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
