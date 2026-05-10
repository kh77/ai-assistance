package com.architect.apiassistant.service;

import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IngestionService {

    private final VectorStore vectorStore;
    private final RestTemplate restTemplate = new RestTemplate();

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void processSwagger(String serviceId, String url, String version) {
        // 1. Fetch the raw Swagger JSON
        Map<String, Object> swagger = restTemplate.getForObject(url, Map.class);
        
        // 2. Extract paths and create individual chunks (simplified logic)
        Map<String, Object> paths = (Map<String, Object>) swagger.get("paths");
        
        List<Document> documents = paths.entrySet().stream().map(entry -> {
            String path = entry.getKey();
            String content = entry.getValue().toString(); // Full endpoint detail

            // 3. Metadata Tagging for Filtering
            return new Document(content, Map.of(
                "service_id", serviceId,
                "api_version", version,
                "type", "swagger_endpoint",
                "path", path
            ));
        }).toList();

        // 4. Save to Vector Store
        vectorStore.add(documents);
    }

    public void processScenario(String title, String content) {
        // Scenarios get a high-priority "type" tag
        Document scenarioDoc = new Document(content, Map.of(
            "type", "scenario",
            "title", title
        ));
        vectorStore.add(List.of(scenarioDoc));
    }
}