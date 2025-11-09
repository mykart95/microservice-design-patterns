package com.karmy.webfluxpatterns.sec01.dto;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@ToString
public class Price {
    private Integer listPrice;
    private Double discountedPrice;
    private Double discount;
    private Double amountSaved;
    private LocalDate endDate;
}
