package com.rpgeuphoriaapi.rest.config.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Slf4j
@Service
public class EncryptionService {

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String KEY_ALGORITHM = "AES";

    @Value("${app.encryption.secret-key}")
    private String secretKey;

    public String encrypt(String data) throws Exception {
        try {
            byte[] iv = new byte[16];
            SecureRandom random = new SecureRandom();
            random.nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);
            byte[] encryptedData = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));

            String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedData);
            String ivBase64 = Base64.getEncoder().encodeToString(iv);

            return encryptedBase64 + ":" + ivBase64;
        } catch (Exception e) {
            log.error("Erro ao criptografar dados", e);
            throw new RuntimeException("Falha na criptografia");
        }
    }

    public String decrypt(String encryptedDataWithIv) throws Exception {
        try {
            String[] parts = encryptedDataWithIv.split(":");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Dados criptografados inválidos");
            }

            byte[] encryptedData = Base64.getDecoder().decode(parts[0]);
            byte[] iv = Base64.getDecoder().decode(parts[1]);

            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);
            byte[] decryptedData = cipher.doFinal(encryptedData);

            return new String(decryptedData, StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("Erro ao descriptografar dados", e);
            throw new RuntimeException("Falha na descriptografia");
        }
    }

    public String encryptToJson(String data) throws Exception {
        String encrypted = encrypt(data);
        return "{\"data\":\"" + encrypted.split(":")[0] + "\",\"iv\":\"" + encrypted.split(":")[1] + "\"}";
    }

    public String decryptFromJson(String data, String iv) throws Exception {
        return decrypt(data + ":" + iv);
    }
}
