package nutrition_project.nutrition.mapper;

import nutrition_project.nutrition.dto.LogDto;
import nutrition_project.nutrition.entities.Log;
import org.springframework.stereotype.Service;

@Service
public class LogMapper {

    public LogDto convertLogToLogDto(Log log){
        return LogDto.builder()
                .date(log.getDate())
                .Time(log.getTime())
                .food(log.getFood())
                .build();
    }


    public Log convertLogDtoToLog(LogDto logDto){
        return Log.builder()
                .date(logDto.getDate())
                .Time(logDto.getTime())
                .food(logDto.getFood())
                .build();
    }
}
