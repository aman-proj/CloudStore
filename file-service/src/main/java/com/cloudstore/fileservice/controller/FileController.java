package com.cloudstore.fileservice.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;
import org.springframework.core.io.*;
import java.io.*;
import java.nio.file.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/files")
public class FileController {

    private final String UPLOAD_DIR = "uploads/";

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            new File(UPLOAD_DIR).mkdirs();
            String filePath = UPLOAD_DIR + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            RestTemplate restTemplate = new RestTemplate();
            String url = "http://metadata-service:8082/metadata?id="
                    + file.getOriginalFilename()
                    + "&name=" + file.getOriginalFilename();

            restTemplate.postForObject(url, null, String.class);

            return "File uploaded successfully";
        } catch (Exception e) {
            return "Upload failed";
        }
    }

    @GetMapping("/download/{name}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String name) throws Exception {
        Path path = Paths.get("uploads/" + name);
        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + name + "\"")
                .body(resource);
    }
}
