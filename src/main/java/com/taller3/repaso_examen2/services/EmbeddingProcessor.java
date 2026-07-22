package com.taller3.repaso_examen2.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingProcessor {
    @Autowired
    VectorStore vectorStore;

    public void procesar(List<Document> documents) {
        vectorStore.add(documents);

    }
}
