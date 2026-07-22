package com.taller3.repaso_examen2.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DocumentTools {
    @McpTool(description = "Cuenta las palabras del texto")
    public String contarPalabras(
            @McpToolParam(description = "Texto a analizar") String texto) {
            return String.valueOf(texto.trim().split("\\s+").length);
    }

    @McpTool(description = "Obtiene la fecha y hora actual")
    public String obtenerFechaHoraActual() {
        return LocalDateTime.now().toString();
    }

}
