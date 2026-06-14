package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.Edge;
import com.figmaflow.pathMatrix.model.ParsedGraph;
import com.figmaflow.pathMatrix.model.PathStep;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PathFinder {

    public List<List<PathStep>> findAllPaths(
            Map<String,List<Edge>> graph,
            List<String> startNodes,
            Set<String> endNodes,
            ParsedGraph parsed) {

        List<List<PathStep>> allPaths = new ArrayList<>();

        for (String start : startNodes) {
            dfs(start, graph, endNodes,
                    new ArrayList<>(), allPaths, parsed);
        }

        return allPaths;
    }

    private void dfs(String node,
                     Map<String,List<Edge>> graph,
                     Set<String> endNodes,
                     List<PathStep> path,
                     List<List<PathStep>> paths,
                     ParsedGraph parsed) {

        if (endNodes.contains(node)) {
            paths.add(new ArrayList<>(path));
            return;
        }

        for (Edge edge : graph.get(node)) {

            PathStep step = new PathStep(
                    parsed.nodeLabels.get(edge.from),
                    edge.decision,
                    parsed.nodeLabels.get(edge.to)
            );

            path.add(step);

            dfs(edge.to, graph, endNodes, path, paths, parsed);

            path.remove(path.size()-1);
        }
    }
}