package org.math.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operation {
    private Long id;
    private double operand1;
    private double operand2;
    private String operator;
    private double result;
}