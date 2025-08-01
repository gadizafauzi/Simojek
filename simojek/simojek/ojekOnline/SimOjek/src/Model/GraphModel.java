/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.*;
import Model.Edge;
/**
 *
 * @author Lenovo
 */
public class GraphModel {
    private Map<String, List<Edge>> adjList = new HashMap<>();

    public GraphModel() {
        initGraph();
    }

    // Inisialisasi graf sesuai peta
    private void initGraph() {
        addEdge("A", "B", 4);
        addEdge("A", "C", 2);
        addEdge("A", "D", 4);
        addEdge("B", "C", 1);
        addEdge("B", "I", 5);
        addEdge("C", "D", 3);
        addEdge("C", "I", 3);
        addEdge("C", "G", 4);
        addEdge("D", "E", 2);
        addEdge("D", "H", 6);
        addEdge("I", "G", 2);
        addEdge("E", "G", 2);
        addEdge("E", "H", 1);
        addEdge("E", "F", 5);
        addEdge("H", "F", 2);

        makeUndirected(); // agar bisa dua arah
    }

    // Tambahkan edge ke adjacency list
    private void addEdge(String src, String dest, double weight) {
        adjList.computeIfAbsent(src, k -> new ArrayList<>()).add(new Edge(src, dest, weight));
    }

    // Buat graf menjadi tidak berarah (balikkan edge)
    private void makeUndirected() {
        Map<String, List<Edge>> undirected = new HashMap<>();
        for (String node : adjList.keySet()) {
            for (Edge edge : adjList.get(node)) {
                undirected.computeIfAbsent(edge.getSource(), k -> new ArrayList<>()).add(edge);
                undirected.computeIfAbsent(edge.getDestination(), k -> new ArrayList<>())
                    .add(new Edge(edge.getDestination(), edge.getSource(), edge.getWeight()));
            }
        }
        adjList = undirected;
    }

    // Getter untuk adjacency list
    public Map<String, List<Edge>> getAdjacencyList() {
        return adjList;
    }
}


