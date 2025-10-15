package com.omni.requestProcessing.RequestValidator.controller;

import com.omni.requestProcessing.RequestValidator.dto.RequestDTO;
import com.omni.requestProcessing.RequestValidator.dto.ResponseDTO;
import com.omni.requestProcessing.RequestValidator.dto.WrapperDTO;
import com.omni.requestProcessing.RequestValidator.service.RequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/userRequest")
@Validated
public class RequestController {

    private final RequestService service;

    public RequestController(RequestService service) {
        this.service = service;
    }

    @PostMapping("/check")
    public ResponseEntity<ResponseDTO> requestValidator(@Valid @RequestBody WrapperDTO wrapper){
        return ResponseEntity.ok(service.validate(wrapper.getRequests()));
    }
}
