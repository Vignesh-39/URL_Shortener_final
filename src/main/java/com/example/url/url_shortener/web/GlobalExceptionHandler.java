package com.example.url.url_shortener.web;

import com.example.url.url_shortener.dto.ApiError;
import com.example.url.url_shortener.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> nf(NotFoundException ex, HttpServletRequest r){
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), r.getRequestURI());
    }
    @ExceptionHandler(GoneException.class)
    public ResponseEntity<ApiError> gone(GoneException ex, HttpServletRequest r){
        return build(HttpStatus.GONE, ex.getMessage(), r.getRequestURI());
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> bad(BadRequestException ex, HttpServletRequest r){
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), r.getRequestURI());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> val(MethodArgumentNotValidException ex, HttpServletRequest r){
        String msg = ex.getBindingResult().getAllErrors().getFirst().getDefaultMessage();
        return build(HttpStatus.BAD_REQUEST, msg, r.getRequestURI());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> any(Exception ex, HttpServletRequest r){
        return build(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), r.getRequestURI());
    }
    private ResponseEntity<ApiError> build(HttpStatus s, String m, String path){
        return ResponseEntity.status(s).body(new ApiError(s.value(), s.getReasonPhrase(), m, path));
    }
}
