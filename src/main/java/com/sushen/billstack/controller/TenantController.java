package com.sushen.billstack.controller;
import java.util.List;
import com.sushen.billstack.dto.TenantDTO;
import com.sushen.billstack.dto.UserDTO;
import com.sushen.billstack.dto.TenantRequest;
import com.sushen.billstack.entity.Tenant;
import com.sushen.billstack.service.TenantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping
    public Tenant createTenant(@RequestBody TenantRequest request) {

        Tenant tenant = new Tenant();
        tenant.setCompanyName(request.getName());
        tenant.setCompanyEmail(request.getEmail());
        tenant.setSubscriptionPlan("FREE"); // default plan

        return tenantService.createTenant(tenant);
    }

    @GetMapping
    public List<TenantDTO> getAllTenants() {
        return tenantService.getAllTenantDTOs();
    }
}