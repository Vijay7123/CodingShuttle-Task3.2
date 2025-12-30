package com.maverick.tasks.Task3_2.advices;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<?>> handleRuntimeException(RuntimeException ex)
    {
        ApiError apiError = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .exception(ex.getClass().getSimpleName())
                .message(ex.getMessage())
                .build();

        return exceptionResponse(apiError);
    }


    // utility function
    private ResponseEntity<ApiResponse<?>> exceptionResponse(ApiError apiError){
        return new ResponseEntity<>(new ApiResponse<>(apiError),apiError.getStatus());
    }

}
