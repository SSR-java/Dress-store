package org.example.dressstore.helper.security;


import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class OneTimeKeyGenerator {

    public static void main(String[] args) {
        try {

            KeyGenerator key = KeyGenerator.getInstance("AES");
            key.init(256);
            SecretKey secretKey = key.generateKey();
            String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());
            System.out.println(encodedKey);

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(e);
        }
    }
}
