package com.taller3.repaso_examen2.Rest;

import com.taller3.repaso_examen2.services.EmbeddingProcessor;
import com.taller3.repaso_examen2.services.FileProcessor;
import com.taller3.repaso_examen2.services.TransformerProcessor;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class IngestController {

    @Autowired
    FileProcessor fileProcessor;
    @Autowired
    EmbeddingProcessor embeddingProcessor;
    @Autowired
    TransformerProcessor transformerProcessor;

    @PostMapping("api/ingest")
    public Map<String, Object> ingest (@RequestParam("fila")MultipartFile file) throws IOException {
        List<Document> documents = fileProcessor.procesar(file);
        List<Document> splitted = transformerProcessor.procesar(documents);
        embeddingProcessor.procesar(splitted);
        return Map.of("chunks", splitted.size());
    }

}
