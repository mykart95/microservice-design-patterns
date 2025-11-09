package com.karmy.webfluxpatterns.sec01.client;

import com.karmy.webfluxpatterns.sec01.dto.PromotionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class PromotionClient {

    private final WebClient client;

    public PromotionClient(@Value("${sec01.promotion-service.url}") String promotionServiceUrl) {
        this.client = WebClient.builder()
                .baseUrl(promotionServiceUrl)
                .build();
    }

    public Mono<PromotionResponse> getPromotion(Integer id){
        return this.client.get()
                .uri("{id}", id)
                .retrieve()
                .bodyToMono(PromotionResponse.class)
                .onErrorResume(ex->{
                    PromotionResponse pr = new PromotionResponse();
                    pr.setId(0);
                    pr.setType("NO_PROMOTION");
                    pr.setDiscount(0.0);
                    pr.setEndDate(null);
                    return Mono.just(pr);
                });
    }
}
