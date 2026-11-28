package com.codeartist.bookkaro.common.error;

import com.codeartist.bookkaro.cataloge.api.admin.AdminVenueController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
        (basePackageClasses = AdminVenueController.class)
public class GlobalExceptionHandler {
public  static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError>handlieValidation(MethodArgumentNotValidException ex){
        Map<String ,String> error = new HashMap<>();
        for(FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            error.put(fieldError.getField(),fieldError.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(new ApiError(Instant.now(),
                400,"Validation failed",error));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError>handlieException(Exception ex){
        logger.error("Unhandled Exception",ex);
        return ResponseEntity.internalServerError().body(ApiError.of(500,"something went wrong"));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError>handleIllegalException(IllegalArgumentException ex){
        logger.error("Illegal Argument",ex);
        return ResponseEntity.badRequest().body(ApiError.of(400,"Invalid Argument Provided "+ex.getMessage()));
    }
}
