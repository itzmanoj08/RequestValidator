package com.omni.requestProcessing.RequestValidator.service;

import com.omni.requestProcessing.RequestValidator.dto.RequestDTO;
import com.omni.requestProcessing.RequestValidator.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestServiceImp implements RequestService{
    @Override
    public ResponseDTO validate(List<RequestDTO> lst) {
        return new ResponseDTO("Validate "+ lst.size()+" fields",lst);
    }
}
