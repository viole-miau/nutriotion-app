package nutrition_project.nutrition.controller;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.mapper.FoodMapper;
import nutrition_project.nutrition.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    FoodService foodService;
    @Autowired
    FoodMapper foodMapper;

    @PostMapping("/createFood")
    public ResponseEntity<FoodDto>createFood(@RequestBody FoodDto foodDto){
        FoodDto savedFood=foodMapper.convertFoodToFoodDto(foodService.createFood(foodDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFood);
    }

    @GetMapping("/getFood/{id}")
    public ResponseEntity<FoodDto>getFoodById(@PathVariable int id){
        FoodDto foodDto=foodService.getFood(id);
        return ResponseEntity.ok(foodDto);
    }

    @GetMapping("getAllFoods")
    public ResponseEntity<List<FoodDto>>getAllFoods(){
        List<FoodDto>foodDtoList=foodService.getAllFoods();
        return ResponseEntity.ok(foodDtoList);
    }

    @PutMapping("editFood/{id}")
    public ResponseEntity<FoodDto>editFood(@PathVariable int foodId,
                                           @RequestBody FoodDto foodDto){
        return ResponseEntity.ok(foodMapper.convertFoodToFoodDto(foodService.editFood
                (foodDto,foodId)));

    }

    @DeleteMapping("deleteFood/{id}")
    public ResponseEntity<Void>deleteFood(@PathVariable int foodId){
        foodService.deleteFood(foodId);
        return ResponseEntity.noContent().build();
    }



}




