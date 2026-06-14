package com.sushen.billstack.service;
import java.util.List;
import com.sushen.billstack.dto.TenantDTO;
import com.sushen.billstack.dto.UserDTO;
import com.sushen.billstack.entity.Tenant;
import com.sushen.billstack.entity.User;
import com.sushen.billstack.repository.TenantRepository;
import com.sushen.billstack.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;

    public UserService(UserRepository userRepository,
                       TenantRepository tenantRepository) {
        this.userRepository = userRepository;
        this.tenantRepository = tenantRepository;
    }

    public User createUser(Long tenantId, User user) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        user.setTenant(tenant);

        return userRepository.save(user);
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
    public List<User> getUsersByTenant(Long tenantId) {
        return userRepository.findByTenantId(tenantId);
    }
}