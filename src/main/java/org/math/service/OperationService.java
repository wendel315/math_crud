package org.math.service;

import org.math.dto.OperationRequest;
import org.math.exception.ResourceNotFoundException;
import org.math.model.Operation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OperationService {

    private final Map<Long, Operation> operationHistory = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public Operation calculateAndSave(OperationRequest request) {
        double result = performCalculation(request.getOperand1(), request.getOperand2(), request.getOperator());
        Long newId = idCounter.incrementAndGet();
        Operation operation = new Operation(newId, request.getOperand1(), request.getOperand2(), request.getOperator(), result);
        operationHistory.put(newId, operation);
        return operation;
    }

    public Operation findById(Long id) {
        Operation operation = operationHistory.get(id);
        if (operation == null) {
            throw new ResourceNotFoundException("Operation not found with id: " + id);
        }
        return operation;
    }

    public List<Operation> findAll() {
        return new ArrayList<>(operationHistory.values());
    }

    public Operation update(Long id, OperationRequest request) {
        if (!operationHistory.containsKey(id)) {
            throw new ResourceNotFoundException("Operation not found with id: " + id);
        }
        double result = performCalculation(request.getOperand1(), request.getOperand2(), request.getOperator());
        Operation updatedOperation = new Operation(id, request.getOperand1(), request.getOperand2(), request.getOperator(), result);
        operationHistory.put(id, updatedOperation);
        return updatedOperation;
    }

    public void delete(Long id) {
        if (operationHistory.remove(id) == null) {
            throw new ResourceNotFoundException("Operation not found with id: " + id);
        }
    }

    private double performCalculation(double operand1, double operand2, String operator) {
        return switch (operator.toUpperCase()) {
            case "ADD" -> operand1 + operand2;
            case "SUBTRACT" -> operand1 - operand2;
            case "MULTIPLY" -> operand1 * operand2;
            case "DIVIDE" -> {
                if (operand2 == 0) {
                    throw new IllegalArgumentException("Division by zero is not allowed.");
                }
                yield operand1 / operand2;
            }
            default -> throw new IllegalArgumentException("Invalid operator: " + operator);
        };
    }
}