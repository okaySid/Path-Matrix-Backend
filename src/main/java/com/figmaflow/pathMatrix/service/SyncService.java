package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.Constants.Constant;
import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.repository.FigmaRepo;
import com.figmaflow.pathMatrix.repository.VersionRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SyncService {

    @Autowired
    VersionRepo versionRepo;

    @Autowired
    FigmaRepo figmaRepo;

    @Autowired
    AddNewVersion addNewVersion;

    @Autowired
    AddProjectToDB addProjectToDB;

    @Autowired
    FigmaJson figmaJson;

    @Value("${app.use-mock-figma}")
    private boolean useMockFigma;

    private static final Logger logger = LoggerFactory.getLogger(SyncService.class);

    public ResponseEntity<ApiResponse> updateVersion(String url) throws Exception{

        List<Object[]> rows = versionRepo.getDataFromUrl(url);
        Object[] row = rows.getFirst();

        Map<String,Object> body = new HashMap<>();
        body.put("jsonData", row[0]);
        body.put("version", row[1]);
        body.put("name", row[2]);
        body.put("token", row[3]);

        String token = (String)body.get("token");
        String currentData = (String) body.get("jsonData");

        if(useMockFigma){
            Constant.savedJsonData = "sync";
        }
        else {
            Constant.savedJsonData = (String) figmaJson.urlToJson(url, token);
        }

//        Constant.savedJsonData = (String) figmaJson.urlToJson(url, token);
//        Constant.savedJsonData = "sync";

        String newJsonData = Constant.savedJsonData;
        Integer version = ((Integer) body.get("version") ) + 1;
        String name = (String) body.get("name");

        if(!currentData.equals(newJsonData)){
            System.out.println("in link");

            Map<String, Object> data = new HashMap<>();
            data.put("name",name);
            data.put("url",url);
            data.put("token",token);
            data.put("version",version);
            logger.info("{} synced to new version {}", name, version);
            return addProjectToDB.addUrl(data);

//            return addNewVersion.newVersion(data);
        }
        else {
//            return "data up to date !!!!";
            return ResponseEntity.ok(
                    new ApiResponse("data up to date !!!!", null, true)
            );
        }

    }


}
