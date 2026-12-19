package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.service.S3Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/s3")
public class S3Controller {

    private final S3Service s3Service;

    public S3Controller(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file) {

        String fileName = s3Service.uploadFile(file);

        return ResponseEntity.ok(
                "File uploaded successfully! File name: " + fileName
        );
    }
}