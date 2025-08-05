package com.example.file_metadata_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class FileMetadata {
    private String filename;
    private String s3Url;
    private long size;
    private String uploadTimestamp;
}
