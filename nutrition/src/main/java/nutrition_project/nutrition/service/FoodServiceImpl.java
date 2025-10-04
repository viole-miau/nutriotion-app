package nutrition_project.nutrition.service;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.entities.Food;
import nutrition_project.nutrition.exception.FoodNotFoundException;
import nutrition_project.nutrition.mapper.FoodMapper;
import nutrition_project.nutrition.repo.FoodRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FoodServiceImpl implements FoodService{

    @Autowired
    FoodMapper foodMapper;
    @Autowired
    FoodRepo foodRepo;

    @Override
    public Food createFood(FoodDto foodDto) {
        return foodRepo.save(foodMapper.convertFoodDtoToFood(foodDto));
    }

    @Override
    public Food editFood(FoodDto foodDto, int foodId) {
        Food food=foodMapper.convertFoodDtoToFood(foodDto);
        food.setId(foodId);
        return foodRepo.save(food);
    }

    @Override
    public void deleteFood(int foodId) {
        if(!foodRepo.existsById(foodId)){
            throw new FoodNotFoundException("food no. "+foodId+" not found.");
        }
        foodRepo.deleteById(foodId);
    }

    @Override
    public FoodDto getFood(int foodId) {//todo implement optional

        Food food=foodRepo.findById(foodId).orElseThrow(()->
                new FoodNotFoundException("food no. "+foodId+" not found."));
        //The repository returns an Optional, not a Food, here we unwrap the Food from the
        //Optional

        return foodMapper.convertFoodToFoodDto(food);
    }

    @Override
    public List<FoodDto> getAllFoods() {//todo
        List<Food> foodList=this.foodRepo.findAll();
        List<FoodDto>foodDtoList=new ArrayList<>();

        for(Food food:foodList){
            foodDtoList.add(foodMapper.convertFoodToFoodDto(food));
        }

        return foodDtoList;
    }


}
