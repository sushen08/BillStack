package com.sushen.billstack.dto;

import java.time.LocalDateTime;

public class InvoiceDTO {

    private Long id;
    private Double amount;
    private String status;
    private LocalDateTime createdAt;
    private Long tenantId;

    public InvoiceDTO(Long id, Double amount, String status,
                      LocalDateTime createdAt, Long tenantId) {
        this.id = id;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
        this.tenantId = tenantId;
    }

    public Long getId() { return id; }
    public Double getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getTenantId() { return tenantId; }
}