package nutrition_project.nutrition.dto;

import lombok.*;
import nutrition_project.nutrition.objects.Nutrients;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class FoodDto {

    private String name;

    private Nutrients nutrients;


}
