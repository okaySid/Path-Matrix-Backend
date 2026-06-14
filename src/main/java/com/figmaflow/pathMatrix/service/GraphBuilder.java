package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.Edge;
import com.figmaflow.pathMatrix.model.ParsedGraph;

import java.util.*;

public class GraphBuilder {

    public Map<String, List<Edge>> buildAdjacencyList(ParsedGraph parsed) {

        Map<String, List<Edge>> graph = new HashMap<>();

        for (String id : parsed.nodeLabels.keySet()) {
            graph.put(id, new ArrayList<>());
        }

        for (Edge e : parsed.edges) {
            if (graph.containsKey(e.from))
                graph.get(e.from).add(e);
        }

        return graph;
    }

    public List<String> findStartNodes(ParsedGraph parsed) {

        Set<String> validNodes = parsed.nodeLabels.keySet();
        Set<String> internalTargets = new HashSet<>();

        for (Edge e : parsed.edges) {

            boolean sourceInsideFrame = validNodes.contains(e.from);
            boolean targetInsideFrame = validNodes.contains(e.to);

            // Only consider edges fully inside the frame
            if (sourceInsideFrame && targetInsideFrame) {
                internalTargets.add(e.to);
            }
        }

        List<String> starts = new ArrayList<>();

        for (String nodeId : validNodes) {
            if (!internalTargets.contains(nodeId)) {
                starts.add(nodeId);
            }
        }

        return starts;
    }

    public Set<String> findEndNodes(ParsedGraph parsed) {

        Set<String> validNodes = parsed.nodeLabels.keySet();
        Set<String> internalSources = new HashSet<>();

        for (Edge e : parsed.edges) {

            boolean sourceInsideFrame = validNodes.contains(e.from);
            boolean targetInsideFrame = validNodes.contains(e.to);

            if (sourceInsideFrame && targetInsideFrame) {
                internalSources.add(e.from);
            }
        }

        Set<String> ends = new HashSet<>();

        for (String nodeId : validNodes) {
            if (!internalSources.contains(nodeId)) {
                ends.add(nodeId);
            }
        }

        return ends;
    }
}