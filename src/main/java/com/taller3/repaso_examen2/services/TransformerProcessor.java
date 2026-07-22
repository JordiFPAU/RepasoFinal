package com.taller3.repaso_examen2.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransformerProcessor {

    public List<Document> procesar(List<Document> documents) {
        TokenTextSplitter splitter =  TokenTextSplitter.builder()
                .withChunkSize(300)
                .build();
        return splitter.split(documents);

    }
}
