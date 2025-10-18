package com.varun.banking.aws;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.varun.banking.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Service
public class SqsService {
    
    private static final Logger logger = LoggerFactory.getLogger(SqsService.class);
    
    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper;
    
    @Value("${aws.sqs.transaction-queue:}")
    private String transactionQueueUrl;
    
    @Value("${aws.sqs.audit-queue:}")
    private String auditQueueUrl;
    
    @Value("${banking.aws.enabled:false}")
    private boolean awsEnabled;
    
    public SqsService(@Autowired(required = false) SqsClient sqsClient, ObjectMapper objectMapper) {
        this.sqsClient = sqsClient;
        this.objectMapper = objectMapper;
    }
    
    public void sendTransactionMessage(Transaction transaction) {
        if (!awsEnabled || sqsClient == null) {
            logger.debug("AWS SQS disabled - skipping transaction message for transaction: {}", transaction.getId());
            return;
        }
        
        try {
            String messageBody = objectMapper.writeValueAsString(transaction);
            
            SendMessageRequest request = SendMessageRequest.builder()
                    .queueUrl(transactionQueueUrl)
                    .messageBody(messageBody)
                    .build();
            
            sqsClient.sendMessage(request);
            logger.info("Transaction message sent to SQS: {}", transaction.getId());
            
        } catch (Exception e) {
            logger.error("Failed to send transaction message to SQS", e);
        }
    }
    
    public void sendAuditMessage(String auditData) {
        if (!awsEnabled || sqsClient == null) {
            logger.debug("AWS SQS disabled - skipping audit message");
            return;
        }
        
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .queueUrl(auditQueueUrl)
                    .messageBody(auditData)
                    .build();
            
            sqsClient.sendMessage(request);
            logger.info("Audit message sent to SQS");
            
        } catch (Exception e) {
            logger.error("Failed to send audit message to SQS", e);
        }
    }
}