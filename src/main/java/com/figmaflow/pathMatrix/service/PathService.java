package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.Edge;
import com.figmaflow.pathMatrix.model.ParsedGraph;
import com.figmaflow.pathMatrix.model.PathStep;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PathService {

    private final FigJamParser parser = new FigJamParser();
    private final GraphBuilder graphBuilder = new GraphBuilder();
    private final PathFinder pathFinder = new PathFinder();

    public List<List<PathStep>> generatePaths(String figmaJson) throws Exception {

        // Step 1 — Extract nodes + edges from JSON
        ParsedGraph parsedGraph = parser.parse(figmaJson);

        // Step 2 — Convert edges into adjacency list graph
        Map<String, List<Edge>> graph = graphBuilder.buildAdjacencyList(parsedGraph);

        // Step 3 — Find start nodes
        List<String> startNodes = graphBuilder.findStartNodes(parsedGraph);

        // Step 4 — Find end nodes
        Set<String> endNodes = graphBuilder.findEndNodes(parsedGraph);

        // Step 5 — Run DFS to find all paths
        return pathFinder.findAllPaths(graph, startNodes, endNodes, parsedGraph);
    }

}
