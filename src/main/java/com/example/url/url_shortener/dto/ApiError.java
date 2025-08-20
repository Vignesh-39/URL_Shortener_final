package com.example.url.url_shortener.dto;
import java.time.Instant;

public class ApiError {
    private Instant timestamp = Instant.now();
    private int status; private String error; private String message; private String path;
    public ApiError() {}
    public ApiError(int s, String e, String m, String p){status=s; error=e; message=m; path=p;}
    // getters/setters …
}
