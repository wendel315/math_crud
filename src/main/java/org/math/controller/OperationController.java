package org.math.controller;

import org.math.dto.OperationRequest;
import org.math.model.Operation;
import org.math.service.OperationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/operations")
public class OperationController {

    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Operation> createOperation(@RequestBody OperationRequest request) {
        Operation newOperation = operationService.calculateAndSave(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newOperation.getId())
                .toUri();
        return ResponseEntity.created(location).body(newOperation);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<Operation> getOperationById(@PathVariable Long id) {
        Operation operation = operationService.findById(id);
        return ResponseEntity.ok(operation);
    }

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Operation>> getAllOperations() {
        List<Operation> operations = operationService.findAll();
        return ResponseEntity.ok(operations);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<Operation> updateOperation(@PathVariable Long id, @RequestBody OperationRequest request) {
        Operation updatedOperation = operationService.update(id, request);
        return ResponseEntity.ok(updatedOperation);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deleteOperation(@PathVariable Long id) {
        operationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}