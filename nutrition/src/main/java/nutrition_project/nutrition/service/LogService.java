package nutrition_project.nutrition.service;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.dto.LogDto;
import nutrition_project.nutrition.entities.Food;
import nutrition_project.nutrition.entities.Log;
import nutrition_project.nutrition.mapper.LogMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface LogService {



    Log createLog(LogDto foodDto);
    Log editLog(LogDto logDto,int logId);
    void deleteLog(int logId);
    LogDto getLog(int logId);
    List<LogDto> getAllLogs();
}
