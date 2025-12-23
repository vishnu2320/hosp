package com.hms.config.tenant;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.stereotype.Component;

@Component
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver {

    private static final String DEFAULT_TENANT = "public";

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenant = TenantContext.getCurrentTenant();
        System.out.println("TenantIdentifierResolver.resolveCurrentTenantIdentifier() called, TenantContext=" + tenant);
        if (tenant != null) {
            return tenant;
        }
        System.out.println("TenantIdentifierResolver: returning default tenant=" + DEFAULT_TENANT);
        return DEFAULT_TENANT;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}
