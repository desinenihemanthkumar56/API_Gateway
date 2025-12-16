package com.api_example.exceptions;


import com.api_example.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GobleExceptionHandler {

     @ExceptionHandler(ResourceNotFound.class)
     public ResponseEntity<ErrorDto> responseNotFound(ResourceNotFound ex, WebRequest request)
     {
         ErrorDto errorDto=new ErrorDto();
         errorDto.setMessage(ex.getMessage());
         errorDto.setData(new Date());
         errorDto.setUrl (request.getDescription( false));
         return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
     }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> globalExceptionHandling(Exception ex, WebRequest request)

    {
        ErrorDto errorDto=new ErrorDto();
        errorDto.setMessage(ex.getMessage());
        errorDto.setData(new Date());
        errorDto.setUrl (request.getDescription( false));
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
