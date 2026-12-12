package com.codeDecode.foodCatalogue.service;

import com.codeDecode.foodCatalogue.dto.FoodCataloguePage;
import com.codeDecode.foodCatalogue.dto.FoodItemDTO;
import com.codeDecode.foodCatalogue.dto.Restaurant;
import com.codeDecode.foodCatalogue.entity.FoodItem;
import com.codeDecode.foodCatalogue.mapper.FoodItemMapper;
import com.codeDecode.foodCatalogue.repo.FoodItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService
{
    @Autowired
    FoodItemRepo foodItemRepo;

    @Autowired
    RestTemplate restTemplate;

    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO)
    {
        FoodItem foodItemSaved = foodItemRepo.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO));
        return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(foodItemSaved);
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId)
    {
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
        return createFoodCataloguePage(foodItemList, restaurant);
        // food item list
        //restaurantdetails

    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant)
    {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setRestaurant(restaurant);
        foodCataloguePage.setFoodItemsList(foodItemList);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId)
    {
       return restTemplate.getForObject("http://RESTAURANT-SERVICE/restaurant/fetchById/" + restaurantId, Restaurant.class);
    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId)
    {
        return foodItemRepo.findByRestaurantId(restaurantId);
    }
}
