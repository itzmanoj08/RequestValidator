package com.omni.requestProcessing.RequestValidator.service;

import com.omni.requestProcessing.RequestValidator.dto.RequestDTO;
import com.omni.requestProcessing.RequestValidator.dto.ResponseDTO;

import java.util.List;
import java.util.Map;

public interface RequestService {
    public ResponseDTO validate(List<RequestDTO> lst);
}
