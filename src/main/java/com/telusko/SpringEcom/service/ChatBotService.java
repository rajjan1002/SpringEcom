package com.telusko.SpringEcom.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatBotService {

    @Autowired
    private ResourceLoader resourceLoader;

    @Autowired
    private PgVectorStore vectorStore;

    @Autowired
    private ChatClient chatClient;

    public String getBotResponse(String userQuery){

        try {
            System.out.println("\n================= NEW REQUEST =================");
            System.out.println("USER QUERY: " + userQuery);

            // 🔹 Load prompt template
            String promptStringTemplate = new String(
                    resourceLoader
                            .getResource("classpath:prompts/chat-bot-rag-prompts.txt")
                            .getInputStream()
                            .readAllBytes()
            );

            // 🔹 Fetch semantic context
            String context = fetchSemanticContext(userQuery);

            System.out.println("\nFINAL CONTEXT:\n" + context);

            // 🔹 Prepare variables
            Map<String,Object> variables = new HashMap<>();
            variables.put("userQuery", userQuery);
            variables.put("context", context);

            // 🔹 Build prompt
            PromptTemplate promptTemplate = PromptTemplate.builder()
                    .template(promptStringTemplate)
                    .variables(variables)
                    .build();

            // 🔹 Call LLM
            String response = chatClient.prompt(promptTemplate.create())
                    .call()
                    .content();

            System.out.println("\nLLM RESPONSE:\n" + response);
            System.out.println("==============================================\n");

            return response;

        } catch (IOException e){
            e.printStackTrace();
            return "Bot Failed: " + e.getMessage();
        }
    }

    private String fetchSemanticContext(String userQuery) {

        System.out.println("\n🔍 Performing similarity search...");

        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(userQuery)
                        .topK(5)
                     // 🔥 lowered threshold
                        .build()
        );

        System.out.println("DOC COUNT: " + documents.size());

        StringBuilder context = new StringBuilder();

        int index = 1;
        for (Document document : documents) {
            System.out.println("\n--- DOCUMENT " + index + " ---");
            System.out.println("CONTENT: " + document.getFormattedContent());
            System.out.println("METADATA: " + document.getMetadata());

            context.append(document.getFormattedContent()).append("\n");
            index++;
        }

        if (documents.isEmpty()) {
            System.out.println("⚠️ No documents found for this query!");
        }

        return context.toString();
    }
}