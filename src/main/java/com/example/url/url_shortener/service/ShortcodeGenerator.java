package com.example.url.url_shortener.service;
import org.springframework.stereotype.Component;
import java.security.SecureRandom;

@Component
public class ShortcodeGenerator {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final SecureRandom rnd = new SecureRandom();
    public String generate(int len){
        StringBuilder sb=new StringBuilder(len);
        for(int i=0;i<len;i++) sb.append(ALPHABET.charAt(rnd.nextInt(ALPHABET.length())));
        return sb.toString();
    }
}
