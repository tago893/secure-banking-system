package com.varun.banking.aws;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.kms.KmsClient;
import software.amazon.awssdk.services.kms.model.DecryptRequest;
import software.amazon.awssdk.services.kms.model.EncryptRequest;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class EncryptionService {
    
    private static final Logger logger = LoggerFactory.getLogger(EncryptionService.class);
    
    private final KmsClient kmsClient;
    
    @Value("${aws.kms.key-id:}")
    private String kmsKeyId;
    
    @Value("${banking.encryption.enabled:false}")
    private boolean encryptionEnabled;
    
    @Value("${banking.aws.enabled:false}")
    private boolean awsEnabled;
    
    public EncryptionService(@Autowired(required = false) KmsClient kmsClient) {
        this.kmsClient = kmsClient;
    }
    
    public String encrypt(String plaintext) {
        if (!encryptionEnabled || !awsEnabled || kmsClient == null) {
            logger.debug("Encryption disabled - returning plaintext");
            return plaintext;
        }
        
        try {
            EncryptRequest request = EncryptRequest.builder()
                    .keyId(kmsKeyId)
                    .plaintext(SdkBytes.fromString(plaintext, StandardCharsets.UTF_8))
                    .build();
            
            byte[] encryptedData = kmsClient.encrypt(request).ciphertextBlob().asByteArray();
            return Base64.getEncoder().encodeToString(encryptedData);
            
        } catch (Exception e) {
            logger.error("Failed to encrypt data", e);
            throw new RuntimeException("Encryption failed", e);
        }
    }
    
    public String decrypt(String encryptedData) {
        if (!encryptionEnabled || !awsEnabled || kmsClient == null) {
            logger.debug("Encryption disabled - returning data as-is");
            return encryptedData;
        }
        
        try {
            byte[] ciphertext = Base64.getDecoder().decode(encryptedData);
            
            DecryptRequest request = DecryptRequest.builder()
                    .ciphertextBlob(SdkBytes.fromByteArray(ciphertext))
                    .build();
            
            return kmsClient.decrypt(request).plaintext().asString(StandardCharsets.UTF_8);
            
        } catch (Exception e) {
            logger.error("Failed to decrypt data", e);
            throw new RuntimeException("Decryption failed", e);
        }
    }
}