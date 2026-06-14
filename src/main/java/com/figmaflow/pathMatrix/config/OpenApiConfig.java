package com.figmaflow.pathMatrix.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Path Matrix Analyzer API",
                version = "1.0",
                description = "Backend APIs for Path Matrix Analyzer"
        )
)
public class OpenApiConfig {
}