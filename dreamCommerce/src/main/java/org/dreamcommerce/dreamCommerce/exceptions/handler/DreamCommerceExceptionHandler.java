package org.dreamcommerce.dreamCommerce.exceptions.handler;

import org.dreamcommerce.dreamCommerce.dtos.response.DreamCommerceResponse;
import org.dreamcommerce.dreamCommerce.exceptions.DreamCommerceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class DreamCommerceExceptionHandler {

    @ExceptionHandler(DreamCommerceException.class)
    public ResponseEntity<?> handleDreamCommerceException(DreamCommerceException ex) {
        DreamCommerceResponse<?> response = new DreamCommerceResponse<>();

        response.setMessage(ex.getMessage());
        response.setSuccess(ex.getSucess(false));
        response.setErrors(List.of(ex.getLocalizedMessage()));
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentialsException(DreamCommerceException ex) {
        DreamCommerceResponse<?> response = new DreamCommerceResponse<>();

        response.setMessage(ex.getMessage());
        response.setSuccess(ex.getSucess(false));
        response.setErrors(List.of(ex.getLocalizedMessage()));
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(sException.class)
    public ResponseEntity<?> handleException(DreamCommerceException ex) {
        DreamCommerceResponse<?> response = new DreamCommerceResponse<>();

        response.setMessage(ex.getMessage());
        response.setSuccess(ex.getSucess(false));
        response.setErrors(List.of(ex.getLocalizedMessage()));
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
