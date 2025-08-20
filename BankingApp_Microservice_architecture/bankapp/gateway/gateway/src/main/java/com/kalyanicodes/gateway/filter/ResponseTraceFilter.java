package com.kalyanicodes.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ResponseTraceFilter {

    private final Logger logger = LoggerFactory.getLogger(ResponseTraceFilter.class);
    @Autowired
    FilterUtility filterUtility;

    @Bean
    public GlobalFilter postGlobalfilter() {
        return (exchange, chain) -> {
            return chain.filter(exchange).then(Mono.fromRunnable( () -> {
                HttpHeaders requestHeaders = exchange.getResponse().getHeaders();
                String correlationId = filterUtility.getCorrelationId(requestHeaders);
                logger.debug("BankappCorrelationId found in ResponseTraceFilter: {}", correlationId);
                exchange.getResponse().getHeaders().add("bankapp-correlationId", correlationId);
            }));
        };
    }
}
