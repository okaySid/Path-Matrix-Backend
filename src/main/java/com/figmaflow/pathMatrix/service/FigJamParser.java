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


//package com.figmaflow.pathMatrix.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.figmaflow.pathMatrix.model.Edge;
//import com.figmaflow.pathMatrix.model.ParsedGraph;
//
//import java.util.Iterator;
//
//public class FigJamParser {
//
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public ParsedGraph parse(String json) throws Exception {
//
//        ParsedGraph graph = new ParsedGraph();
//        JsonNode root = mapper.readTree(json);
//
//        JsonNode nodes = root.path("nodes");
//
//        if (!nodes.isObject()) {
//            throw new IllegalArgumentException("Invalid FigJam JSON: missing 'nodes' object");
//        }
//
//        Iterator<JsonNode> nodeIterator = nodes.elements();
//
//        while (nodeIterator.hasNext()) {
//            JsonNode document = nodeIterator.next().path("document");
//            walk(document, graph);
//        }
//
//        // Important: remove connectors whose source/target node was not parsed.
//        // This also protects you when invisible nodes are skipped.
//        graph.edges.removeIf(edge ->
//                !graph.nodeLabels.containsKey(edge.from) ||
//                        !graph.nodeLabels.containsKey(edge.to)
//        );
//
//        return graph;
//    }
//
//    private void walk(JsonNode element, ParsedGraph graph) {
//
//        String type = element.path("type").asText();
//
//        if ("SHAPE_WITH_TEXT".equals(type)) {
//
//            boolean isVisible = element.path("visible").asBoolean(true);
//            if (!isVisible) {
//                return;
//            }
//
//            String id = element.path("id").asText();
//            String label = element.path("characters").asText();
//
//            graph.nodeLabels.put(id, label);
//        }
//
//        if ("CONNECTOR".equals(type)) {
//
//            String from = element.path("connectorStart")
//                    .path("endpointNodeId")
//                    .asText();
//
//            String to = element.path("connectorEnd")
//                    .path("endpointNodeId")
//                    .asText();
//
//            String decisionText = element.path("characters").asText();
//
//            if (!from.isEmpty() && !to.isEmpty()) {
//                graph.edges.add(new Edge(from, to, decisionText));
//            }
//        }
//
//        for (JsonNode child : element.path("children")) {
//            walk(child, graph);
//        }
//    }
//}

//package com.figmaflow.pathMatrix.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.figmaflow.pathMatrix.model.Edge;
//import com.figmaflow.pathMatrix.model.ParsedGraph;
//
//public class FigJamParser {
//
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public ParsedGraph parse(String json) throws Exception {
//
//        ParsedGraph graph = new ParsedGraph();
//        JsonNode root = mapper.readTree(json);
//
//        JsonNode children = root
//                .path("nodes")
//                .elements()
//                .next()
//                .path("document")
//                .path("children");
//
//        for (JsonNode element : children) {
//
//            String type = element.path("type").asText();
//
//            // Extract nodes (shapes)
//            if ("SHAPE_WITH_TEXT".equals(type)) {
//
//                // ✅ Skip invisible nodes
//                boolean isVisible = element.path("visible").asBoolean(true); // defaults to true if field absent
//                if (!isVisible) continue;
//
//                String id = element.path("id").asText();
//                String label = element.path("characters").asText();
//                graph.nodeLabels.put(id, label);
//            }
//
//            // Extract edges (connectors)
//            if ("CONNECTOR".equals(type)) {
//                String from = element.path("connectorStart")
//                        .path("endpointNodeId").asText();
//
//                String to = element.path("connectorEnd")
//                        .path("endpointNodeId").asText();
//
//                // ✅ CORRECT — decision text is directly on the connector node
//                String decisionText = element.path("characters").asText();
//
//                graph.edges.add(new Edge(from, to, decisionText));
//            }
//        }
//
//        return graph;
//    }
//}