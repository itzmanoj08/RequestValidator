package com.omni.requestProcessing.RequestValidator.exceptionHandler;

import com.omni.requestProcessing.RequestValidator.dto.RequestDTO;
import com.omni.requestProcessing.RequestValidator.dto.ResponseDTO;
import com.omni.requestProcessing.RequestValidator.dto.WrapperDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class RequestExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO> handler(MethodArgumentNotValidException exception){
        WrapperDTO wrapper = (WrapperDTO) exception.getBindingResult().getTarget();

        // Prepare a copy of RequestDTO list for errors
        List<RequestDTO> errors = new ArrayList<>();
        for (RequestDTO dto : wrapper.getRequests()) {
            // create a copy to hold validation messages
            errors.add(new RequestDTO(
                    dto.getFieldName(),
                    dto.getFieldOption(),
                    dto.getFieldLength(),
                    dto.getFieldValidations(),
                    dto.getFieldType()
            ));
        }

        exception.getBindingResult().getFieldErrors().forEach(err -> {
            String field = err.getField();
            int start = field.indexOf('[') + 1;
            int end = field.indexOf(']');
            int index = Integer.parseInt(field.substring(start, end));
            String property = field.substring(end + 2); // skip "]."

            RequestDTO errorDto = errors.get(index);

            switch (property) {
                case "fieldName" -> errorDto.setFieldName(err.getDefaultMessage());
                case "fieldOption" -> errorDto.setFieldOption(err.getDefaultMessage());
                case "fieldLength" -> errorDto.setFieldLength(err.getDefaultMessage());
                case "fieldValidations" -> errorDto.setFieldValidations(err.getDefaultMessage());
                case "fieldType" -> errorDto.setFieldType(err.getDefaultMessage());
            }
        });

        ResponseDTO response = new ResponseDTO("Validation failed (statusCode: 400)", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO> handleGeneral(Exception ex) {
        ResponseDTO response = new ResponseDTO(
                "Internal server error (statusCode: 500): " + ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}