package org.demo.familywealth.exception;




import org.demo.familywealth.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(
        UserAlreadyExistsException.class)
public ResponseEntity<ApiResponse> handleUserExists(
        UserAlreadyExistsException ex) {

    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(new ApiResponse(ex.getMessage()));
}

@ExceptionHandler(
        InvalidCredentialsException.class)
public ResponseEntity<ApiResponse> handleLogin(
        InvalidCredentialsException ex) {

    return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(new ApiResponse(ex.getMessage()));
}

}