package com.sushen.billstack.service;
import java.util.List;
import com.sushen.billstack.exception.ResourceNotFoundException;
import com.sushen.billstack.dto.TenantDTO;
import com.sushen.billstack.dto.UserDTO;
import com.sushen.billstack.entity.Tenant;
import com.sushen.billstack.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant createTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public List<TenantDTO> getAllTenantDTOs() {
        return tenantRepository.findAll().stream()
                .map(tenant -> new TenantDTO(
                        tenant.getId(),
                        tenant.getCompanyName(),
                        tenant.getSubscriptionPlan(),
                        tenant.getCreatedAt(),
                        tenant.getUsers() == null ? List.of() :
                                tenant.getUsers().stream()
                                        .map(user -> new UserDTO(
                                                user.getId(),
                                                user.getName(),
                                                user.getRole()
                                        ))
                                        .toList()
                ))
                .toList();
    }
    public Tenant getTenantById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));
    }
}