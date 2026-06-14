package com.figmaflow.pathMatrix.repository;

import com.figmaflow.pathMatrix.model.FigmaMain;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.model.Version;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VersionRepo extends JpaRepository<Version, String> {

    @Query("SELECT v.jsonData FROM Version v WHERE v.node.nodeId = :nodeId AND v.versionNumber = :versionNumber")
    String getJsonData(@Param("nodeId") String nodeId,
                       @Param("versionNumber") Integer versionNumber);

    @Query("""
        SELECT f.url, f.name, v.updatedAt, v.versionNumber
        FROM FigmaMain f JOIN f.Versions v
        ORDER BY v.updatedAt DESC
        """)
    List<Object[]> getAllList();


    @Query("""
       SELECT v.jsonData ,v.versionNumber, v.node.name , v.node.token
       FROM Version v
       WHERE v.node.url = :url
       AND v.versionNumber = (
            SELECT MAX(v2.versionNumber)
            FROM Version v2
            WHERE v2.node.url = :url
       )
       """)
    List<Object[]> getDataFromUrl(@Param("url") String url);


    @Query("""
    SELECT v.node.url,
           v.node.name,
           v.updatedAt,
           v.versionNumber
    FROM Version v
    WHERE v.createdBy.username = :username
    ORDER BY v.updatedAt DESC
    """)
    List<Object[]> findByCreatedByUsername(@Param("username") String username);

    @Modifying
    @Transactional
    @Query("""
    DELETE FROM Version v
    WHERE v.node = :nodeId
    AND v.versionNumber = :versionNumber
    """)
    void deleteByNodeIdAndVersion(
            @Param("nodeId") FigmaMain nodeId,
            @Param("versionNumber") Integer versionNumber
    );


    @Query("""
    SELECT v.createdBy FROM Version v
    WHERE v.node = :nodeId
    AND v.versionNumber = :versionNumber
    """)
    Users getCreatedBy(
            @Param("nodeId") FigmaMain nodeId,
            @Param("versionNumber") Integer versionNumber
    );

//    boolean existsByNode_NodeId(String nodeId);

    // Finds a specific version by its parent node and version number
    Optional<Version> findByNodeAndVersionNumber(FigmaMain node, Integer versionNumber);

    // Checks if any versions exist for a given parent node
    boolean existsByNode(FigmaMain node);

}
