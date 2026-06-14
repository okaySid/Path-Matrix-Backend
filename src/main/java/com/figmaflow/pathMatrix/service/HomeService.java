package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.repository.VersionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {

    @Autowired
    FigmaJson jsonData;

    @Autowired
    PathService pathService;

    @Autowired
    VersionRepo versionRepo;


    public Object jsonData(String url, Integer version) throws Exception{

        String nodeId = jsonData.extractNodeId(url);

        return pathService.generatePaths(versionRepo.getJsonData(nodeId, version));

    }


}
