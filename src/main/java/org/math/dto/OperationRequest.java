package org.math.dto;

import lombok.Data;

@Data
public class OperationRequest {
    private double operand1;
    private double operand2;
    private String operator;
}