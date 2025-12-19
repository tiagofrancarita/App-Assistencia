package br.com.franca.ordem_servico_service.infrastructure.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;

@Slf4j
@Service
public class FileStorageService {

    private final Path root = Paths.get("uploads"); // ajuste via properties

    public FileStorageService() {
        try {
            Files.createDirectories(root);
        } catch (IOException e) {
            log.error("Não foi possível criar diretório de uploads", e);
            throw new RuntimeException(e);
        }
    }

    public String store(MultipartFile file, Long ordemId) {
        try {
            String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
            Path target = root.resolve(String.valueOf(ordemId));
            Files.createDirectories(target);
            Path filePath = target.resolve(filename);
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
            String url = filePath.toAbsolutePath().toString(); // em prod, retornaria S3 URL
            log.info("Arquivo armazenado: {}", url);
            return url;
        } catch (IOException e) {
            log.error("Erro ao salvar arquivo", e);
            throw new RuntimeException("Falha ao salvar arquivo", e);
        }
    }
}