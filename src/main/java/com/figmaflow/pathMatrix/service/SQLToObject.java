package com.figmaflow.pathMatrix.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SQLToObject {
    public List<Map<String, Object>> convert(List<Object[]> rows){

        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("url", row[0]);
            map.put("name", row[1]);
            map.put("updatedAt", row[2]);
            map.put("versionNumber", row[3]);
            result.add(map);
        }

        return result;
    }
}
