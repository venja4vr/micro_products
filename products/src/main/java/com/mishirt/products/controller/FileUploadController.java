package com.mishirt.products.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/products/files")
@CrossOrigin(origins = "*")
public class FileUploadController {

    private final String uploadDir = "uploads";

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Archivo vacío");
        }

        try {
            // Crear carpeta si no existe
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            // Nombre original
            String filename = StringUtils.cleanPath(file.getOriginalFilename());

            // Ruta final
            Path targetPath = Paths.get(uploadDir).resolve(filename);
            Files.copy(file.getInputStream(), targetPath);

            // URL pública
            String url = "/products/files/" + filename;

            return ResponseEntity.ok(url);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar archivo");
        }
    }

    // Proveer archivos subidos
    @GetMapping("/{filename}")
    public ResponseEntity<?> getFile(@PathVariable String filename) {
        try {
            Path path = Paths.get(uploadDir).resolve(filename);
            byte[] bytes = Files.readAllBytes(path);
            return ResponseEntity.ok().body(bytes);

        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
