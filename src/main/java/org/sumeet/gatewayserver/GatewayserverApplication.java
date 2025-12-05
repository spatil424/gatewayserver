package org.sumeet.gatewayserver;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

	@Bean
	public RouteLocator demoBankRouterConfig(RouteLocatorBuilder routeLocatorBuilder) {
		return routeLocatorBuilder.routes().route(
						p -> p.path("/demobank/accounts/**")
								.filters(f -> f.rewritePath("/demobank/accounts/(?<segment>.*)", "/${segment}")
										.addResponseHeader("X-Response-Time", LocalDateTime.now().toString()))
								.uri("lb://ACCOUNTS-SERVICE"))
				.route(
						p -> p.path("/demobank/cards/**")
								.filters(f -> f.rewritePath("/demobank/cards/(?<segment>.*)", "/${segment}")
										.addResponseHeader("X-Response-Time", LocalDateTime.now().toString()))
								.uri("lb://CARDS-SERVICE")
				).route(
						p -> p.path("/demobank/loans/**")
								.filters(f -> f.rewritePath("/demobank/loans/(?<segment>.*)", "/${segment}")
										.addResponseHeader("X-Response-Time", LocalDateTime.now().toString())
								).uri("lb://LOANS-SERVICE")
				)
				.build();


//		return routeLocatorBuilder.routes()
//				.route(p -> p.path("/demobank/accounts/**")
//						.filters(f -> f.rewritePath("/demobank/accounts/(?<segment>).*","/${segment}")
//								.addResponseHeader("X-Response-Time",LocalDateTime.now().toString()))
//						.uri("lb://ACCOUNTS-SERVICE")
//				)
//				.route(p -> p.path("/demobank/cards/**")
//						.filters(f -> f.rewritePath("/demobank/cards/(?<segment>).*","/${segment}")
//								.addResponseHeader("X-Response-Time",LocalDateTime.now().toString()))
//								.uri("lb://CARDS-SERVICE")
//				)
//				.route(p -> p.path("/demobanks/loans/**")
//						.filters(f -> f.rewritePath("/demobank/cards/(?<segment>).*","/${segment}")
//								.addResponseHeader("X-RESPONSE-Time",LocalDateTime.now().toString()))
//								.uri("lb://LOANS-SERVICE")
//				)
//				.build();

	}

}
