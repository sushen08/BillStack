package com.sushen.billstack.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TenantDTO {

    private Long id;
    private String companyName;
    private String subscriptionPlan;
    private LocalDateTime createdAt;
    private List<UserDTO> users;

    public TenantDTO(Long id, String companyName, String subscriptionPlan,
                     LocalDateTime createdAt, List<UserDTO> users) {
        this.id = id;
        this.companyName = companyName;
        this.subscriptionPlan = subscriptionPlan;
        this.createdAt = createdAt;
        this.users = users;
    }

    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getSubscriptionPlan() { return subscriptionPlan; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<UserDTO> getUsers() { return users; }
}