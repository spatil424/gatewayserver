package org.sumeet.gatewayserver.filter;


import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Order(1)
@Configuration
public class ResponseFilter {

	private static final Logger log = LoggerFactory.getLogger(ResponseFilter.class);
	private final FilterUtility filterUtility;

	public ResponseFilter(FilterUtility filterUtility){
		super();
		this.filterUtility = filterUtility;
	}

//	@Override
//	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//		return (ex,fi) -> {
//			return chain.filter(ex).then((Mono.fromRunnable(() -> {
//				HttpHeaders requestHeaders = ex.getRequest().getHeaders();
//				String correlationId = filterUtility.getCorrelationId(requestHeaders);
//				log.debug("Updated the correlation id to the outbound headers: {}", correlationId);
//				exchange.getResponse().getHeaders().add(filterUtility.CORRELATION_ID, correlationId);
//
//			})));
//		};
//	}

	@Bean
	public GlobalFilter postGlobalfilter() {
		return (ex,fi) -> {
			return fi.filter(ex).then((Mono.fromRunnable(() -> {
				HttpHeaders requestHeaders = ex.getRequest().getHeaders();
				String correlationId = filterUtility.getCorrelationId(requestHeaders);
				log.debug("Updated the correlation id to the outbound headers: {}", correlationId);
				ex.getResponse().getHeaders().add(filterUtility.CORRELATION_ID, correlationId);

			})));
		};
	}
}
