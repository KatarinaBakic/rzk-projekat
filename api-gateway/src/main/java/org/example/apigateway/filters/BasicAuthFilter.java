package org.example.apigateway.filters;

import org.apache.commons.codec.binary.Base64;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class BasicAuthFilter implements GlobalFilter {

    // Podešavanje validnih korisničkih podataka
    private static final String VALID_USERNAME = "ADMIN_USER";
    private static final String VALID_PASSWORD = "adminUser123";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

        // Proveri da li Authorization header postoji
        if (authorizationHeader != null && authorizationHeader.startsWith("Basic ")) {
            String base64Credentials = authorizationHeader.substring(6);
            String credentials = new String(Base64.decodeBase64(base64Credentials));
            String[] values = credentials.split(":", 2);
            String username = values[0];
            String password = values[1];

            // Ako korisničko ime i lozinka odgovaraju validnim vrednostima
            if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
                return chain.filter(exchange);  // Autentifikacija je uspešna
            }
        }

        // Ako autentifikacija nije uspešna, vraćamo Unauthorized (401)
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}
