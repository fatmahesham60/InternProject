package com.orange.carshow.services.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import lombok.Data;

@Data
public class CarDto {

    private String thumbnail;
    private long makeID;
    private long modelID;
    private MakeDto make ;
    private ModelDto model;
    private long year;
    private long price;
    private long carStatus;



}
