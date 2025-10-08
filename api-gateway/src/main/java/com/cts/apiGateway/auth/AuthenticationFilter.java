package com.cts.apiGateway.auth;

import io.jsonwebtoken.Claims;
import org.apache.http.HttpHeaders;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;

/**
 * Custom authentication filter for Spring Cloud Gateway.
 * It validates a JWT token from the Authorization header and checks
 * if the user has the required role(s) to access a resource.
 */
@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    private final JwtUtil jwtUtil;

    public AuthenticationFilter(JwtUtil jwtUtil) {
        super(Config.class);
        this.jwtUtil = jwtUtil;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            // 1. Check for Authorization header
            if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing authorization header");
            }

            // 2. Get the header and validate it's a Bearer token
            String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid authorization header");
            }

            // 3. Extract token from the header
            String token = authHeader.substring(7);

            try {
                // 4. Validate the JWT token
                jwtUtil.validateToken(token);
                Claims claims = jwtUtil.getAllClaimsFromToken(token);

                // 5. Extract user roles from the token claim (assuming roles are a comma-separated string)
                String rolesClaim = (String) claims.get("roles");
                if (rolesClaim == null || rolesClaim.isEmpty()) {
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User has no roles assigned");
                }
                List<String> userRoles = List.of(rolesClaim.split(","));

                // 6. Check if the user has ANY of the required roles for the route
                // Collections.disjoint returns true if the two lists have no elements in common.
                // If they are disjoint, the user lacks the required role, so we deny access.
                if (Collections.disjoint(userRoles, config.getRoles())) {
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have the required role for this resource");
                }

            } catch (Exception e) {
                // Catches all JWT exceptions (expired, malformed, etc.) and other errors.
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or expired token");
            }

            // 7. If all checks pass, forward the request to the downstream service
            return chain.filter(exchange);
        };
    }

    /**
     * Configuration class for the filter.
     * Allows passing a variable number of required role strings from the route definition.
     */
    public static class Config {

        private List<String> roles;

        /**
         * Constructor that accepts one or more role strings.
         * @param roles A variable number of role names (e.g., "ROLE_USER", "ROLE_ADMIN").
         */
        public Config(String... roles) {
            this.roles = List.of(roles);
        }

        public List<String> getRoles() {
            return roles;
        }

        public void setRoles(List<String> roles) {
            this.roles = roles;
        }
    }
}