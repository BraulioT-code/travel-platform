package com.travel.apigateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class ApiGatewayConfig {

    /**
     * Define cómo el Rate Limiter identifica al cliente.
     * Usamos el header X-Api-Key para la limitación, o la IP si no se provee.
     */
    @Bean
    public KeyResolver apiKeyResolver() {
        return exchange -> Mono.justOrEmpty(
                exchange.getRequest().getHeaders().getFirst("X-Api-Key")
        ).defaultIfEmpty(exchange.getRequest().getRemoteAddress().getHostName());
    }
}