package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.*;
import com.figmaflow.pathMatrix.repository.FigmaRepo;
import com.figmaflow.pathMatrix.repository.VersionRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProjectDeleteService {

    @Autowired
    private FigmaJson figmaJson;

    @Autowired
    private VersionRepo versionRepo;

    @Autowired
    private FigmaRepo figmaRepo;

    @Autowired
    private AuthService authService;

    // Added @Transactional so JPA can safely execute the delete statements
    @Transactional
    public ResponseEntity<ApiResponse> delProject(String url, Integer versionNumber) {

        Users loggedUsers = authService.getLoggedUser();
        Integer loggedUserId = loggedUsers.getId();

        // 1. Fetch the Figma Node
        String nodeId = figmaJson.extractNodeId(url);
        FigmaMain node = figmaRepo.findById(nodeId)
                .orElseThrow(() -> new EntityNotFoundException("Figma node not found"));

        // 2. Fetch the specific Version directly to ensure it exists
        // (Assuming you have or can create this method in VersionRepo)
        Version targetVersion = versionRepo.findByNodeAndVersionNumber(node, versionNumber)
                .orElseThrow(() -> new EntityNotFoundException("Version not found"));

        Users versionCreator = targetVersion.getCreatedBy();

        // 3. Authorization Check
        if (versionCreator.getId().equals(loggedUserId) || loggedUsers.getRole() == Role.ADMIN) {

            // 4. Delete the version
            versionRepo.delete(targetVersion);

            // 5. Parent Cleanup (Your commented-out logic, now fixed)
            // Checks if any other versions remain attached to this specific node
            if (!versionRepo.existsByNode(node)) {
                figmaRepo.delete(node);
            }

//            return "Deleted successfully";
            return ResponseEntity.ok(
              new ApiResponse("Deleted successfully", null, true)
            );
        }

        throw new AccessDeniedException("You do not have permission to delete this version.");
    }
}