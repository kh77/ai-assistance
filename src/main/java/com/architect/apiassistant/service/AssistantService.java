package com.architect.apiassistant.service;


import com.architect.apiassistant.model.ApiAssistantResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public AssistantService(ChatClient.Builder builder, VectorStore vectorStore) {
        this.chatClient = builder.build();
        this.vectorStore = vectorStore;
    }

    public ApiAssistantResponse getAssistantResponse(String userQuery, String currentService) {
        // 1. Build the SearchRequest as before
        SearchRequest searchRequest = SearchRequest.builder()
                .query(userQuery)
                .topK(5)
                .filterExpression("service_id == '" + currentService + "' || type == 'scenario'")
                .build();

        // 2. Use the .advisors() method with the Builder pattern[cite: 1, 4]
        return chatClient.prompt()
                .user(userQuery)
                .advisors(
                        // Use the builder to avoid the "protected access" error
                        QuestionAnswerAdvisor.builder(vectorStore)
                                .searchRequest(searchRequest)
                                .build()
                )
                .call()
                .entity(ApiAssistantResponse.class);

    }
}