package com.figmaflow.pathMatrix.model;

public class PathStep {
    public String fromNode;
    public String decision;
    public String toNode;

    public PathStep(String fromNode, String decision, String toNode) {
        this.fromNode = fromNode;
        this.decision = decision;
        this.toNode = toNode;
    }
}
