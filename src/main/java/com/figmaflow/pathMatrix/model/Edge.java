package com.figmaflow.pathMatrix.model;

public class Edge {
    public String from;
    public String to;
    public String decision;

    public Edge(String from, String to, String decision) {
        this.from = from;
        this.to = to;
        this.decision = decision;
    }
}
