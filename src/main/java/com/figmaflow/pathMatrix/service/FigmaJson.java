package com.figmaflow.pathMatrix.service;
import com.figmaflow.pathMatrix.repository.FigmaRepo;
import org.springframework.http.HttpHeaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

//import java.net.http.HttpHeaders;

@Service
public class FigmaJson {

//    @Autowired
//    HomeService service;
    @Autowired
    PathService service;

    @Autowired
    FigmaRepo repo;


    public Object urlToJson(String url, String figmaAuth) throws Exception {
        System.out.println("service2");


        String[] parts = url.split("/");
        String filekey = parts[4];
        String nodeId  = extractNodeId(url);

        String jsonBody ;

        System.out.println(nodeId);

            System.out.println("in link");
            String apiUrl = "https://api.figma.com/v1/files/" + filekey + "/nodes?ids=" + nodeId;
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-Figma-Token", figmaAuth);

            HttpEntity<String> entity = new HttpEntity<>(headers);

            RestTemplate restTemplate = new RestTemplate();

            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.GET,
                    entity,
                    String.class
            );
            jsonBody = response.getBody();

        return jsonBody;
    }

    public String extractNodeId(String url) {
        String[] split = url.split("node-id=");
        String afterNodeId = split[1];
        if (afterNodeId.contains("%")) {
            return afterNodeId.split("%")[0];
        } else if (afterNodeId.contains("&")) {
            return afterNodeId.split("&")[0];
        } else {
            return afterNodeId;
        }
    }


}
