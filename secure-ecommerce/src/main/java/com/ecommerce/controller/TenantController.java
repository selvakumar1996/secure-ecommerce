package com.ecommerce.controller;

import com.ecommerce.model.entity.Tenant;
import com.ecommerce.security.multitenancy.TenantContext;
import com.ecommerce.service.TenantService;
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
    public Tenant createTenant(@RequestBody Tenant tenant) {
        return tenantService.createTenant(tenant);
    }

    @GetMapping
    public List<Tenant> getTenants() {
        return tenantService.getAllTenants();
    }

    @GetMapping("/current")
    public String getCurrentTenant() {
        return "Current Tenant: " + TenantContext.getTenant();
    }
}
