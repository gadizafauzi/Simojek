/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Model.Edge;
import Model.GraphModel;

import java.util.*;
/**
 *
 * @author Lenovo
 */
public class RouteController {
     private GraphModel graph;

    public RouteController(GraphModel graph) {
        this.graph = graph;
    }

    public List<String> cariRuteTerpendek(String asal, String tujuan) {
        Map<String, Double> jarak = new HashMap<>();
        Map<String, String> sebelumnya = new HashMap<>();
        PriorityQueue<String> antrian = new PriorityQueue<>(Comparator.comparingDouble(jarak::get));

        for (String simpul : graph.getAdjacencyList().keySet()) {
            jarak.put(simpul, Double.MAX_VALUE);
        }
        jarak.put(asal, 0.0);
        antrian.add(asal);

        while (!antrian.isEmpty()) {
            String sekarang = antrian.poll();

            if (sekarang.equals(tujuan)) break;

            for (Edge edge : graph.getAdjacencyList().get(sekarang)) {
                String tetangga = edge.getDestination();
                double totalJarak = jarak.get(sekarang) + edge.getWeight();

                if (totalJarak < jarak.get(tetangga)) {
                    jarak.put(tetangga, totalJarak);
                    sebelumnya.put(tetangga, sekarang);
                    antrian.add(tetangga);
                }
            }
        }

        // Rekonstruksi jalur
        List<String> jalur = new ArrayList<>();
        String langkah = tujuan;
        while (langkah != null) {
            jalur.add(langkah);
            langkah = sebelumnya.get(langkah);
        }

        Collections.reverse(jalur);
        return jalur;
    }

    public double hitungTotalJarak(List<String> jalur) {
        double total = 0.0;
        Map<String, List<Edge>> graphData = graph.getAdjacencyList();

        for (int i = 0; i < jalur.size() - 1; i++) {
            String dari = jalur.get(i);
            String ke = jalur.get(i + 1);
            for (Edge edge : graphData.get(dari)) {
                if (edge.getDestination().equals(ke)) {
                    total += edge.getWeight();
                    break;
                }
            }
        }
        return total;
    }
}





