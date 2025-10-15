package com.omni.requestProcessing.RequestValidator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestDTO {

    @NotBlank(message = "Field name is mandatory")
    private String fieldName;
    @NotBlank(message = "Field option is required")
    private String fieldOption;

    @NotBlank(message = "Field length is required")
    @Pattern(regexp = "\\d+", message = "Field length must be numeric")
    private String fieldLength;

    @NotBlank(message = "Field validations regex is required")
    private String fieldValidations;

    @NotBlank(message = "Field type is required")
    private String fieldType;
}
