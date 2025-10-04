package nutrition_project.nutrition.service;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.entities.Food;

import java.util.List;

public interface FoodService {
    Food createFood(FoodDto foodDto);
    Food editFood(FoodDto foodDto,int foodId);
    void deleteFood(int foodId);
    FoodDto getFood(int foodId);
    List<FoodDto>getAllFoods();



}
