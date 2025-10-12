package nutrition_project.nutrition.mapper;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.entities.Food;
import nutrition_project.nutrition.objects.Nutrients;
import org.springframework.stereotype.Service;

@Service
public class FoodMapper {

    public FoodDto convertFoodToFoodDto(Food food){

        Nutrients nutrients= Nutrients.builder()
                .baseUnitName(food.getBaseUnitName())
                .baseUnitInGrams(food.getBaseUnitInGrams())
                .carbs(food.getCarbs())
                .fat(food.getFat())
                .protein(food.getProtein())
                .build();

        return FoodDto.builder()
                .name(food.getName())
                .nutrients(nutrients)
                .build();
    }

    public Food convertFoodDtoToFood(FoodDto foodDto){

        return Food.builder()
                .name(foodDto.getName())
                .baseUnitInGrams(foodDto.getNutrients().getBaseUnitInGrams())
                .baseUnitName(foodDto.getNutrients().getBaseUnitName())
                .carbs((foodDto.getNutrients().getCarbs()))
                .fat(foodDto.getNutrients().getFat())
                .protein(foodDto.getNutrients().getProtein())
                .build();
    }
}
