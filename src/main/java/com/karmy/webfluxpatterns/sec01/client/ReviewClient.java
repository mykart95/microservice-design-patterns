package com.karmy.webfluxpatterns.sec01.client;

import com.karmy.webfluxpatterns.sec01.dto.Review;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;

@Component
public class ReviewClient {

    private final WebClient client;

    public ReviewClient(@Value("${sec01.review-service.url}") String reviewServiceUrl) {
        this.client= WebClient.builder()
                .baseUrl(reviewServiceUrl)
                .build();
    }

    public Mono<List<Review>> getReviews(Integer id){
        return this.client.get()
                .uri("{id}", id)
                .retrieve()
                .bodyToFlux(Review.class)
                .collectList()
                .onErrorReturn(Collections.EMPTY_LIST);
    }
}
