package com.ducat.SpringBoot20.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class BikeDTO {

    private String bikeModel;
    private String bikeName;
    private String color;
    private double price;

    
}
