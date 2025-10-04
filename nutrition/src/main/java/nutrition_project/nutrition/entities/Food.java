package nutrition_project.nutrition.entities;

import jakarta.persistence.*;
import lombok.*;
import nutrition_project.nutrition.objects.Nutrients;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Entity
@Table(name="foods")
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "baseUnitName")
    private String baseUnitName;

    @Column(name = "baseUnitInGrams")
    private double baseUnitInGrams;

    @Column(name = "protein")
    private double protein;

    @Column(name = "fat")
    private double fat;

    @Column(name = "carbs")
    private double carbs;










}
