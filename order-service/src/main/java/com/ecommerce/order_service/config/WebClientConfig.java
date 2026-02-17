package com.ecommerce.order_service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class WebClientConfig {

//    No Service Discovery:
//    RestClient.create() creates a basic client that relies on your computer's standard DNS.
//    It cannot translate inventory-service into an IP address.
//    No Interceptor:
//    It lacks the "interceptor" needed to stop the request and
//    ask Eureka for the service's location before sending it.
    @Bean
    public RestClient restClient(){
        return RestClient.create();
    }






}
