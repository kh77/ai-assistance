package com.architect.apiassistant.api;


import java.util.Map;

import com.architect.apiassistant.service.IngestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/ingest")
public class IngestionController {

    private final IngestionService ingestionService;

    public IngestionController(IngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    // Endpoint to dump a Swagger URL
    @PostMapping("/swagger")
    public ResponseEntity<String> ingestSwagger(
            @RequestParam String serviceId,
            @RequestParam String swaggerUrl,
            @RequestParam(defaultValue = "v1") String version) {
        
        ingestionService.processSwagger(serviceId, swaggerUrl, version);
        return ResponseEntity.ok("Ingestion started for " + serviceId);
    }

    // Endpoint to dump a manual Scenario file
    @PostMapping("/scenario")
    public ResponseEntity<String> ingestScenario(@RequestBody Map<String, String> scenarioData) {
        ingestionService.processScenario(
            scenarioData.get("title"), 
            scenarioData.get("content")
        );
        return ResponseEntity.ok("Scenario saved to vector store");
    }
}