package com.figmaflow.pathMatrix.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.figmaflow.pathMatrix.model.Edge;
import com.figmaflow.pathMatrix.model.ParsedGraph;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class FigJamParser {

    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Maps every descendant node inside a collapsed section
     * to the section id.
     *
     * Example:
     * 92:196 -> 92:195
     * 92:197 -> 92:195
     * 92:198 -> 92:195
     */
    private final Map<String, String> collapsedNodeMap = new HashMap<>();

    public ParsedGraph parse(String json) throws Exception {

        ParsedGraph graph = new ParsedGraph();

        JsonNode root = mapper.readTree(json);

        JsonNode nodes = root.path("nodes");

        if (!nodes.isObject()) {
            throw new IllegalArgumentException(
                    "Invalid FigJam JSON: missing 'nodes' object"
            );
        }

        Iterator<JsonNode> nodeIterator = nodes.elements();

        while (nodeIterator.hasNext()) {

            JsonNode document = nodeIterator.next()
                    .path("document");

            // Root section/document should NOT be collapsed
            walk(document, graph, true);
        }

        // Remove invalid edges
        graph.edges.removeIf(edge ->
                !graph.nodeLabels.containsKey(edge.from)
                        || !graph.nodeLabels.containsKey(edge.to)
        );

        return graph;
    }

    private void walk(JsonNode element,
                      ParsedGraph graph,
                      boolean isRootSection) {

        String type = element.path("type").asText();

        /*
         * Collapse only INTERNAL sections.
         * Root section is traversed normally.
         */
        if ("SECTION".equals(type) && !isRootSection) {

            String sectionId = element.path("id").asText();
            String sectionName = element.path("name").asText();

            graph.nodeLabels.put(sectionId, sectionName);

            // Register all descendants as belonging
            // to this section.
            mapDescendantsToSection(element, sectionId);

            // Do NOT traverse inside this section.
            return;
        }

        /*
         * Normal Shape node
         */
        if ("SHAPE_WITH_TEXT".equals(type)) {

            boolean isVisible =
                    element.path("visible").asBoolean(true);

            if (!isVisible) {
                return;
            }

            String id = element.path("id").asText();
            String label = element.path("characters").asText();

            graph.nodeLabels.put(id, label);
        }

        /*
         * Connector
         */
        if ("CONNECTOR".equals(type)) {

            String from = element.path("connectorStart")
                    .path("endpointNodeId")
                    .asText();

            String to = element.path("connectorEnd")
                    .path("endpointNodeId")
                    .asText();

            String decisionText =
                    element.path("characters").asText();

            // Redirect internal nodes to section node
            from = collapsedNodeMap.getOrDefault(from, from);
            to = collapsedNodeMap.getOrDefault(to, to);

            if (from.isEmpty() || to.isEmpty()) {
                return;
            }

            // Example:
            // ShapeA -> ShapeB
            // both inside Pending section
            // becomes Pending -> Pending
            if (from.equals(to)) {
                return;
            }

            graph.edges.add(
                    new Edge(from, to, decisionText)
            );
        }

        /*
         * Continue recursion
         */
        for (JsonNode child : element.path("children")) {
            walk(child, graph, false);
        }
    }

    /**
     * Recursively maps all descendants of a section
     * to the section id.
     */
    private void mapDescendantsToSection(JsonNode element,
                                         String sectionId) {

        String id = element.path("id").asText();

        if (!id.isEmpty()) {
            collapsedNodeMap.put(id, sectionId);
        }

        for (JsonNode child : element.path("children")) {
            mapDescendantsToSection(child, sectionId);
        }
    }
}
