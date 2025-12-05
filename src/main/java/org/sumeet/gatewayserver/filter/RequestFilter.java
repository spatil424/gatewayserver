package org.sumeet.gatewayserver.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Order(1)
@Component
public class RequestFilter implements GlobalFilter {

	private static final Logger log = LoggerFactory.getLogger(RequestFilter.class);

	@Autowired
	FilterUtility filterUtility;


	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		HttpHeaders httpHeaders = exchange.getRequest().getHeaders();
		if(isCorrelationIdPresent(httpHeaders)){
			log.debug("demoBank-correlation-id found in RequestTraceFilter : {}",
					filterUtility.getCorrelationId(httpHeaders));
		} else{
			String correlation_id = generateCorrelationId();
			exchange = filterUtility.setCorrelationId(exchange,correlation_id);
			log.debug("demoBank-correlation-id generated in RequestTraceFilter : {}", correlation_id);
		}
		return chain.filter(exchange);
	}

	private String generateCorrelationId() {
		return java.util.UUID.randomUUID().toString();
	}

	private boolean isCorrelationIdPresent(HttpHeaders httpHeaders) {
		if(filterUtility.getCorrelationId(httpHeaders) != null)
			return true;
		else
			return false;
	}
}
