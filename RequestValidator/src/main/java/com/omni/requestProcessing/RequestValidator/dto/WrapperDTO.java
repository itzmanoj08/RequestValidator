package com.omni.requestProcessing.RequestValidator.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WrapperDTO {

    @Valid
    private List<RequestDTO> requests;
}
