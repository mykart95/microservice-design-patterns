package com.karmy.webfluxpatterns.sec01.client;

import com.karmy.webfluxpatterns.sec01.dto.ProductResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ProductClient {

    private final WebClient client;

    public ProductClient(@Value("${sec01.product-service.url}") String productServiceUrl) {
        this.client = WebClient.builder()
                .baseUrl(productServiceUrl)
                .build();
    }

    public Mono<ProductResponse> getProduct(Integer id){
        return  this.client.get()
                .uri("{id}", id)
                .retrieve()
                .bodyToMono(ProductResponse.class)
                .onErrorResume(ex->Mono.empty());
    }


}
