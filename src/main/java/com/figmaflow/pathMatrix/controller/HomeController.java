package com.figmaflow.pathMatrix.controller;


import com.figmaflow.pathMatrix.exception.FigmaProcessingException;
import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class HomeController {

    @Autowired
    HomeService homeService;

    @GetMapping("/greet")
    public String greet(){
        return "pppppppppppppppppppp";
    }

    @GetMapping("/paths")
    public ResponseEntity<ApiResponse> jsonDataUrl(@RequestParam String url, @RequestParam Integer version)  {
        System.out.println("controller");

        try {
            Object data = homeService.jsonData(url, version);
            return ResponseEntity.ok(
                    new ApiResponse("Path matrix", data, true)
            );
        } catch (Exception e) {
//            return "this version does not exist\n" + e;
            throw new FigmaProcessingException("Failed to load data from Figjam try after sometime");
        }
    }


}
