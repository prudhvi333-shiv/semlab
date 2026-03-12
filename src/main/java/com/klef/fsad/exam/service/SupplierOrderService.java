package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    public SupplierOrder addSupplierOrder(SupplierOrder supplierOrder) {
        if (supplierOrder.getSupplierOrderId() == null) {
            throw new IllegalArgumentException("SupplierOrder ID must be provided and cannot be null");
        }
        return supplierOrderRepository.save(supplierOrder);
    }

    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAllByOrderByDateDesc();
    }

    public Optional<SupplierOrder> getSupplierOrderById(Long id) {
        return supplierOrderRepository.findById(id);
    }
}
