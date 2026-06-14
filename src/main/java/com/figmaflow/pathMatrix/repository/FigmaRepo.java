package com.figmaflow.pathMatrix.repository;

import com.figmaflow.pathMatrix.model.FigmaMain;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.SimpleTimeZone;

@Repository
public interface FigmaRepo extends JpaRepository<FigmaMain, String> {

//    @Query("SELECT f.token FROM FigmaMain f WHERE f.url = :url")
//    String getTokenFromUrl(@Param("url") String url);

    List<FigmaMain> findByCreatedByUsername(String username);

    boolean existsByName(String name);
    boolean existsByNodeId(String nodeId);

    FigmaMain findByNodeId(String nodeId);

    @Modifying
    @Transactional
    @Query("""
    DELETE FROM FigmaMain v
    WHERE v.nodeId = :nodeId
    """)
    void deleteByNodeId(
            @Param("nodeId") String nodeId
    );

}
