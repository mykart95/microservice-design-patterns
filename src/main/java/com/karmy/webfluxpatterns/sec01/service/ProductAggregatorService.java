package com.karmy.webfluxpatterns.sec01.service;

import com.karmy.webfluxpatterns.sec01.client.ProductClient;
import com.karmy.webfluxpatterns.sec01.client.PromotionClient;
import com.karmy.webfluxpatterns.sec01.client.ReviewClient;
import com.karmy.webfluxpatterns.sec01.dto.*;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductAggregatorService {

   private final ProductClient productClient;
   private final PromotionClient promotionClient;
   private final ReviewClient reviewClient;

    public ProductAggregatorService(ProductClient productClient, PromotionClient promotionClient, ReviewClient reviewClient) {
        this.productClient = productClient;
        this.promotionClient = promotionClient;
        this.reviewClient = reviewClient;
    }

    public Mono<ProductAggregator> aggregateProductDetails(Integer id){
       return Mono.zip(
                productClient.getProduct(id),
                promotionClient.getPromotion(id),
                reviewClient.getReviews(id)
        ).map(t->toDto(t.getT1(), t.getT2(), t.getT3()));

    }

    private ProductAggregator toDto(ProductResponse product, PromotionResponse promotion, List<Review> reviews){
        Price price = new Price();
        Double amountSaved = product.getPrice() * promotion.getDiscount() / 100;
        Double discountedPrice =product.getPrice() - amountSaved;
        price.setDiscountedPrice(discountedPrice);
        price.setAmountSaved(amountSaved);
        price.setDiscount(promotion.getDiscount());
        price.setListPrice(product.getPrice());
        price.setEndDate(promotion.getEndDate());
        return ProductAggregator.create(
                product.getId(),
                product.getCategory(),
                product.getDescription(),
                price,
                reviews
        );
    }

}
