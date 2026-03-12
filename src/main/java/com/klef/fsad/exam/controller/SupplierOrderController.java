package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier-orders")
@CrossOrigin(origins = "*")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    /**
     * POST - Add a new SupplierOrder.
     * SupplierOrder ID must be provided in the request body and cannot be null.
     */
    @PostMapping
    public ResponseEntity<?> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            if (supplierOrder.getSupplierOrderId() == null) {
                return ResponseEntity.badRequest()
                        .body("SupplierOrder ID is required and cannot be null");
            }
            SupplierOrder saved = supplierOrderService.addSupplierOrder(supplierOrder);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET - Retrieve all SupplierOrders.
     */
    @GetMapping
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
        return ResponseEntity.ok(orders);
    }

    /**
     * GET by ID - Retrieve a single SupplierOrder by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        return supplierOrderService.getSupplierOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
