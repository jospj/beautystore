package com.beautystore.security.tenant;

import com.beautystore.security.AuthenticatedUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class TenantContextFilter extends OncePerRequestFilter {

    private static final String TENANT_HEADER = "X-Tenant-Id";
    private static final Set<String> TENANT_REQUIRED_PATH_PREFIXES = Set.of("/api/v1/service-offerings");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String tenantId = request.getHeader(TENANT_HEADER);
        boolean tenantRequired = TENANT_REQUIRED_PATH_PREFIXES.stream().anyMatch(prefix -> request.getRequestURI().startsWith(prefix));

        if (tenantRequired && !StringUtils.hasText(tenantId)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required header X-Tenant-Id");
            return;
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (StringUtils.hasText(tenantId)
                && authentication != null
                && authentication.getPrincipal() instanceof AuthenticatedUser principal
                && !tenantId.equals(principal.tenantId())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Tenant header does not match authenticated user tenant");
            return;
        }

        if (StringUtils.hasText(tenantId)) {
            TenantContext.setTenantId(tenantId);
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
