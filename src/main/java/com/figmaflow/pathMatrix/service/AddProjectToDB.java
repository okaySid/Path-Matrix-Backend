package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.Constants.Constant;
import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.FigmaMain;
import com.figmaflow.pathMatrix.model.Version;
import com.figmaflow.pathMatrix.repository.FigmaRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class AddProjectToDB {

    @Autowired
    FigmaRepo figmaRepo;

    @Autowired
    FigmaJson figmaJson;

    @Autowired
    AuthService authService;

    @Value("${app.use-mock-figma}")
    private boolean useMockFigma;

    private static final Logger logger = LoggerFactory.getLogger(AddProjectToDB.class);


    //    @Autowired
//    FigmaJson service;
    public ResponseEntity<ApiResponse> addUrl(Object urlList) throws Exception {

        Map<String, Object> map = (Map<String, Object>) urlList;

        FigmaMain node = new FigmaMain();

        Integer version = (Integer) map.get("version");

        String nodeId = figmaJson.extractNodeId((String) map.get("url"));

        Optional<FigmaMain> existingNode = figmaRepo.findById(nodeId);

        if (existingNode.isPresent() && version == 1) {
            FigmaMain data = existingNode.get();
            String str = "This project already exists by name '" + data.getName() + "'";
//            return "This project already exists by name '" + data.getName() + "'";
            return ResponseEntity.status(409).body(
                    new ApiResponse(str, null, false)
            );
        }

        String projectName = (String) map.get("name");

        if (projectName != null && version != null && version == 1) {
            if (figmaRepo.existsByName(projectName)) {
//                return "Same project name already exists";
                return ResponseEntity.status(409).body(
                        new ApiResponse("Same project name already exists", null, false)
                );
            }
        }

        node.setNodeId(nodeId);
        node.setUrl((String) map.get("url"));
        node.setName((String) map.get("name"));
        node.setToken((String) map.get("token"));
        node.setCreatedBy(authService.getLoggedUser());

        Version v1 = new Version();
        String jsonData;
        if(Constant.savedJsonData != null){
            jsonData = Constant.savedJsonData;
        }
        else {

            if(useMockFigma){
                jsonData = "adding url";
            }
            else{
                jsonData = (String) figmaJson.urlToJson( (String) map.get("url"), (String)map.get("token") );
            }

//            jsonData = (String) figmaJson.urlToJson( (String) map.get("url"), (String)map.get("token") );
//            jsonData = "adding url";
        }

        v1.setJsonData(jsonData);
        v1.setUpdatedAt(LocalDateTime.now());
        v1.setVersionNumber((Integer.valueOf((map.get("version")).toString())));
        v1.setNode(node);
        v1.setCreatedBy(authService.getLoggedUser());

        node.getVersions().add(v1);

        figmaRepo.save(node);
        Constant.savedJsonData = null;
//        return "saved new data";
        logger.info("saved new project : {}", node.getName());
        return ResponseEntity.ok(
                new ApiResponse("saved new data", null, true)
        );
    }
}
