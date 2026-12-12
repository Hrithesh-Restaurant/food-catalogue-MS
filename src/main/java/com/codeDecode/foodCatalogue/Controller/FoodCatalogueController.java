package com.codeDecode.foodCatalogue.Controller;

import com.codeDecode.foodCatalogue.dto.FoodCataloguePage;
import com.codeDecode.foodCatalogue.dto.FoodItemDTO;
import com.codeDecode.foodCatalogue.entity.FoodItem;
import com.codeDecode.foodCatalogue.service.FoodCatalogueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodCatalogue")
@CrossOrigin
public class FoodCatalogueController
{
    @Autowired
    FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO)
    {
       FoodItemDTO foodItemSaved = foodCatalogueService.addFoodItem(foodItemDTO);
       return new ResponseEntity<>(foodItemSaved, HttpStatus.OK);
    }

    @GetMapping("/fetchRestaurantAndFoodItemById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantDetailsWithFoodMenu(@PathVariable Integer restaurantId)
    {
        FoodCataloguePage foodCataloguePage  =  foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
        return new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);
    }
}

