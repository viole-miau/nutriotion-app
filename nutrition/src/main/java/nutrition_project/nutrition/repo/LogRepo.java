package nutrition_project.nutrition.repo;

import nutrition_project.nutrition.entities.Food;
import nutrition_project.nutrition.entities.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepo extends JpaRepository<Log, Integer> {
}
