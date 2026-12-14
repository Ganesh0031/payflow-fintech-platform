package com.example.payflow_backend.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class TokenHashUtil {
    public static String hashToken(String token){
        try{
            MessageDigest digest=
                    MessageDigest.getInstance("SHA-256");
             byte [] hash=digest.digest(
                     token.getBytes(StandardCharsets.UTF_8)
             );
             return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
