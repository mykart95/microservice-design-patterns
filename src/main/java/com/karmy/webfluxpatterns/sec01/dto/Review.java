package com.karmy.webfluxpatterns.sec01.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Review {
    private Integer id;
    private String user;
    private String comment;
    private Integer rating;
}
