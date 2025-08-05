package com.example.file_metadata_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.file_metadata_service.model.FileMetadata;

import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import java.util.HashMap;
import java.util.Map;

@Service
public class DynamoDbService {

    private final DynamoDbClient dynamoDbClient;
    private final String tableName;

    public DynamoDbService(DynamoDbClient dynamoDbClient, @Value("${aws.dynamodb.table-name}") String tableName) {
        this.dynamoDbClient = dynamoDbClient;
        this.tableName = tableName;
    }

    public void saveMetadata(FileMetadata metadata) {
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("filename", AttributeValue.builder().s(metadata.getFilename()).build());
        item.put("s3Url", AttributeValue.builder().s(metadata.getS3Url()).build());
        item.put("size", AttributeValue.builder().n(String.valueOf(metadata.getSize())).build());
        item.put("uploadTimestamp", AttributeValue.builder().s(metadata.getUploadTimestamp()).build());

        PutItemRequest request = PutItemRequest.builder()
                .tableName(tableName)
                .item(item)
                .build();

        dynamoDbClient.putItem(request);
    }
}
