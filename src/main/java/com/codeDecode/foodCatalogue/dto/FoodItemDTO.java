package com.codeDecode.foodCatalogue.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemDTO
{
    private Integer id;
    private String itemName;
    private String itemDescription;
    private Boolean veg;
    private Double price;
    private Integer restaurantId;
    private Integer quantity;
}
