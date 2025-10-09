package com.cts.apiGateway;

import com.cts.apiGateway.auth.AuthenticationFilter;
import jakarta.ws.rs.HttpMethod;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RouteConfig {

    private final AuthenticationFilter authFilter;

    public RouteConfig(AuthenticationFilter authFilter) {
        this.authFilter = authFilter;
    }

    @Bean
    RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                // Rule 1: Public access to view packages (GET requests)
                .route("package-service-public", r -> r.path("/package-api/**")
                        .and().method(HttpMethod.GET) // Apply only to GET
                        .uri("lb://PACKAGE-SERVICE"))

                // Rule 2: Agent-only access to create, update, delete packages
                .route("package-service-protected", r -> r.path("/package-api/**")
                        .and().method(HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE) // Apply to CUD
                        .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_AGENT", "ROLE_ADMIN")))) // SECURE IT!
                        .uri("lb://PACKAGE-SERVICE"))

                // You can add similar rules for other services
//                .route("REVIEW-SERVICE",
//                        r -> r.path("/review-api/**")
//                                .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_USER")))) // Example: Only users can review
//                                .uri("lb://REVIEW-SERVICE"))

                .route("BOOKING-SERVICE",
                        r -> r.path("/booking-api/**")
                                .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_USER")))) // Example: Only users can book
                                .uri("lb://BOOKING-SERVICE"))

                // USER-SERVICE auth endpoints must be public
                .route("USER-SERVICE",
                        r -> r.path("/user-api/auth/**") // e.g., /user-api/auth/login, /user-api/auth/register
                                .uri("lb://USER-SERVICE"))

                // It protects all user endpoints (like /users, /users/{username})
                .route("user-service-protected", r -> r.path("/user-api/users/**")
                        .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_USER")))) // Requires at least USER role
                        .uri("lb://USER-SERVICE"))

                // Rule 1: Public access to view review (GET requests)
                .route("review-service-public", r -> r.path("/review-api/reviews/package/**")
                        .and().method(HttpMethod.GET) // Apply only to GET
                        .uri("lb://REVIEW-SERVICE"))

                // Rule 2: User-only access to create review
//                .route("review-service-protected", r -> r.path("/review-api/review/create")
//                        .and().method(HttpMethod.POST)
//
//                        .uri("lb://REVIEW-SERVICE"))
                .route("review-service-protected", r -> r.path("/review-api/reviews")
                        .and().method(HttpMethod.POST)
                        .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_USER")))) // SECURE IT!
                        .uri("lb://REVIEW-SERVICE"))
                .route("review-service-protected-reply", r -> r.path("/review-api/reviews/{id}/reply")
                        .and().method(HttpMethod.PATCH)
                        .filters(f -> f.filter(authFilter.apply(new AuthenticationFilter.Config("ROLE_AGENT")))) // SECURE IT!
                        .uri("lb://REVIEW-SERVICE"))
                .build();
    }
}