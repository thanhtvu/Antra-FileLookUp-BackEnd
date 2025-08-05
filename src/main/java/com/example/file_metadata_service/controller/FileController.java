package com.example.file_metadata_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.file_metadata_service.model.FileMetadata;
import com.example.file_metadata_service.service.DynamoDbService;
import com.example.file_metadata_service.service.S3Service;

import java.util.Map;

@RestController
@RequestMapping("/api/files")
// IMPORTANT: Configure CORS for your frontend URL in a real application
@CrossOrigin(origins = "*") // Allows all origins for development

public class FileController {

    private final S3Service s3Service;
    private final DynamoDbService dynamoDbService;

    public FileController(S3Service s3Service, DynamoDbService dynamoDbService) {
        this.s3Service = s3Service;
        this.dynamoDbService = dynamoDbService;
    }

    @GetMapping("/presigned-url")
    public ResponseEntity<Map<String, String>> getPresignedUrl(@RequestParam String filename) {
        String url = s3Service.generatePresignedUrl(filename);
        return ResponseEntity.ok(Map.of("url", url));
    }

    @PostMapping("/metadata")
    public ResponseEntity<Void> saveFileMetadata(@RequestBody FileMetadata metadata) {
        dynamoDbService.saveMetadata(metadata);
        return ResponseEntity.ok().build();
    }
}
