package com.codeDecode.foodCatalogue.dto;

import com.codeDecode.foodCatalogue.entity.FoodItem;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodCataloguePage
{
    public List<FoodItem> foodItemsList;

    private Restaurant restaurant;
}
