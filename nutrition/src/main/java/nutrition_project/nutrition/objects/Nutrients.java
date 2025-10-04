package nutrition_project.nutrition.objects;

import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Nutrients {

    private String baseUnitName;
    private double baseUnitInGrams;

    private double carbs;
    private double fat;
    private double protein;

    private double getCalsFromCarbs(){
        return carbs*4;
    }

    private double getCalsFromProtein(){
        return protein*4;
    }

    private double getCalsFromFat(){
        return fat*9;
    }

    private double getTotalCals(){
        return (carbs*4)+(protein*4)+(fat*9);
    }
}
