package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    @Id
    @NotNull(message = "SupplierOrder ID must be provided and cannot be null")
    @Column(name = "supplier_order_id", nullable = false, unique = true)
    private Long supplierOrderId;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "order_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "supplier_name", length = 255)
    private String supplierName;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "description", length = 500)
    private String description;

    public SupplierOrder() {
    }

    public SupplierOrder(Long supplierOrderId, String name, LocalDate date, String status) {
        this.supplierOrderId = supplierOrderId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Long getSupplierOrderId() {
        return supplierOrderId;
    }

    public void setSupplierOrderId(Long supplierOrderId) {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
