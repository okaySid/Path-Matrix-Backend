package com.figmaflow.pathMatrix.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "figma_node_versions",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"node_id", "version_Number"})
        }
)
public class Version {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int versionId ;

    private LocalDateTime updatedAt;

    @Lob
    @Column(columnDefinition = "TEXT", nullable = false)
    private String jsonData;

    private Integer versionNumber;

    @ManyToOne
    @JoinColumn(name = "node_id", nullable = false)
    private FigmaMain node;

    public void setCreatedBy(Users createdBy) {
        this.createdBy = createdBy;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Users createdBy;

    public Users getCreatedBy() {
        return createdBy;
    }

    public void setVersionId(int versionId) {
        this.versionId = versionId;
    }

    public void setNode(FigmaMain node) {
        this.node = node;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public int getVersionId() {
        return versionId;
    }

    public FigmaMain getNode() {
        return node;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getJsonData() {
        return jsonData;
    }

    public Integer getVersionNumber() {
        return versionNumber;
    }

}
