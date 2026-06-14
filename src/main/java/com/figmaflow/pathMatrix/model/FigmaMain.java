package com.figmaflow.pathMatrix.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "figma_nodes")
public class FigmaMain {


    @Id
    private String nodeId;

    private String name;

    private String token;

    private String url;

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setVersions(List<Version> Versions) {
        this.Versions = Versions;
    }

    public String getNodeId() {
        return nodeId;
    }

    public List<Version> getVersions() {
        return Versions;
    }

    public String getUrl() {
        return url;
    }

    public String getToken() {
        return token;
    }

    public String getName() {
        return name;
    }

    @OneToMany(mappedBy = "node", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Version> Versions = new ArrayList<>();

    public void setCreatedBy(Users createdBy) {
        this.createdBy = createdBy;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Users createdBy;

    public Users getCreatedBy() {
        return createdBy;
    }
}


