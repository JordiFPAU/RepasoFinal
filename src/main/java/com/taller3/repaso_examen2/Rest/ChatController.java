package com.taller3.repaso_examen2.Rest;

import com.taller3.repaso_examen2.dto.ChatRequest;
import com.taller3.repaso_examen2.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.UUID;
import java.util.Vector;

@RestController
public class ChatController {

    final ChatClient chatClient;

    @Value("classpath:/prompts/systemPrompt.st")
    Resource SystemPrompt;

    @Autowired
    VectorStore vectorStore;

    public  ChatController(ChatClient.Builder builder, ChatMemory chatMemory){
        this.chatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();

    }

    @GetMapping("/api/chat")
    public ChatResponse chat(@RequestBody ChatRequest request){

        String conversarionId = request.conversationID() != null
                ? request.conversationID()
                : UUID.randomUUID().toString();

        var searchRequest = SearchRequest.builder()
                .query(request.Message())
                .topK(3)
                .build();
        List<Document> resultados = vectorStore.similaritySearch(searchRequest);
        List<String> sources = resultados.stream()
                .map(Document::getText)
                .toList();
        String contexto = String.join(System.lineSeparator(), sources);
        String answer = chatClient.prompt()
                .system(promptSystemSpec ->  promptSystemSpec
                        .text(SystemPrompt)
                        .param("context", contexto))
                .user(request.Message())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversarionId))
                .call()
                .content();
        return new ChatResponse(answer, sources, request.conversationID());

    }


}
